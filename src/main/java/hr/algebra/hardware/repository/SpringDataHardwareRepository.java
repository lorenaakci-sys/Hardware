package hr.algebra.hardware.repository;

import hr.algebra.hardware.domain.Hardware;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataHardwareRepository extends JpaRepository<Hardware, Long> {

    Optional<Hardware> findBySifra(String sifra);

    void deleteBySifra(String sifra);
}