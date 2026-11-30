package hr.algebra.hardware.repository;
import hr.algebra.hardware.domain.Hardware;
import java.util.List;
import java.util.Optional;

public interface HardwareRepository {

    List<Hardware> findAll();

    Optional<Hardware> findBySifra(String sifra);

    void save(Hardware hardware);

    Optional<Hardware> update(String sifra, Hardware hardware);

    boolean hardwareBySifraExists(String sifra);

    boolean deleteBySifra(String sifra);

}
