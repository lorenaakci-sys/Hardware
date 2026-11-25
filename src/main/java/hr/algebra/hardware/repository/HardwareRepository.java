package hr.algebra.hardware.repository;
import hr.algebra.hardware.domain.Hardware;
import java.util.List;
import java.util.Optional;

public interface HardwareRepository {

    List<Hardware> findAll();

    Optional<Hardware> findBySifra(String sifra);

    void save(Hardware hardware);

    void update(String sifra, Hardware hardware);

    void deleteBySifra(String sifra);

}
