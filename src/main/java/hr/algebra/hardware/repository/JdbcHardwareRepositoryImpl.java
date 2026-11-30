package hr.algebra.hardware.repository;

import hr.algebra.hardware.domain.Hardware;
import hr.algebra.hardware.domain.HardwareType;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Primary
@Repository
@AllArgsConstructor
public class JdbcHardwareRepositoryImpl implements HardwareRepository {

    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Hardware> findAll() {
        return jdbcTemplate.query("SELECT * FROM Hardware", new HardwareMapper());
    }

    private static class HardwareMapper implements RowMapper<Hardware> {

        @Override
        public Hardware mapRow(ResultSet rs, int i) throws SQLException {
            Hardware newHardware = new Hardware();

            newHardware.setId(rs.getLong("ID"));
            newHardware.setNaziv(rs.getString("NAZIV"));
            newHardware.setSifra(rs.getString("SIFRA"));
            newHardware.setCijena(rs.getBigDecimal("CIJENA"));
            newHardware.setTip(HardwareType.valueOf(rs.getString("TIP")));
            newHardware.setKolicina(rs.getInt("KOLICINA"));

            return newHardware;
        }
    }

    @Override
    public Optional<Hardware> findBySifra(String sifra) {
        List<Hardware> hardwareList = jdbcTemplate.query(
                "SELECT * FROM Hardware WHERE SIFRA = ?",
                new HardwareMapper(),
                sifra
        );

        return hardwareList.stream().findFirst();
    }

    @Override
    public void save(Hardware hardware) {
        Integer nextId = jdbcTemplate.queryForObject(
                "SELECT COALESCE(MAX(ID), 0) + 1 FROM Hardware",
                Integer.class
        );

        hardware.setSifra("HW" + nextId);

        final String SQL = "INSERT INTO Hardware (naziv, sifra, cijena, tip, kolicina) VALUES (?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, hardware.getNaziv());
            ps.setString(2, hardware.getSifra());
            ps.setBigDecimal(3, hardware.getCijena());
            ps.setString(4, hardware.getTip().name());
            ps.setInt(5, hardware.getKolicina());
            return ps;
        }, keyHolder);

        hardware.setId(keyHolder.getKey().longValue());
    }

    @Override
    public boolean hardwareBySifraExists(String sifra) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM Hardware WHERE SIFRA = ?",
                Integer.class,
                sifra
        );

        return count > 0;
    }

    @Override
    public Optional<Hardware> update(String sifra, Hardware hardware) {
        if (hardwareBySifraExists(sifra)) {
            final String SQL = "UPDATE Hardware SET naziv = ?, cijena = ?, tip = ?, kolicina = ? WHERE sifra = ?";

            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(SQL);
                ps.setString(1, hardware.getNaziv());
                ps.setBigDecimal(2, hardware.getCijena());
                ps.setString(3, hardware.getTip().name());
                ps.setInt(4, hardware.getKolicina());
                ps.setString(5, sifra);
                return ps;
            });

            hardware.setSifra(sifra);
            return Optional.of(hardware);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public boolean deleteBySifra(String sifra) {
        if (hardwareBySifraExists(sifra)) {
            jdbcTemplate.update("DELETE FROM Hardware WHERE SIFRA = ?", sifra);
            return true;
        } else {
            return false;
        }
    }

}