package hr.algebra.hardware.repository;

import hr.algebra.hardware.domain.Type;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataTypeRepository extends JpaRepository<Type, Long> {

    Optional<Type> findByNaziv(String naziv);

}
