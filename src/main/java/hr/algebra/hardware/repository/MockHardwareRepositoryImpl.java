package hr.algebra.hardware.repository;
import hr.algebra.hardware.domain.Hardware;
import hr.algebra.hardware.domain.HardwareType;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class MockHardwareRepositoryImpl implements HardwareRepository {

    private List<Hardware> listOfHardware = new ArrayList<>();

    public MockHardwareRepositoryImpl() {

        listOfHardware.add(new Hardware(null, "AMD Ryzen 5 5600", "CPU001", new BigDecimal("150.00"), HardwareType.CPU, 10));
        listOfHardware.add(new Hardware(null, "NVIDIA RTX 4060", "GPU001", new BigDecimal("320.00"), HardwareType.GPU, 5));
        listOfHardware.add(new Hardware(null, "Kingston Fury 16GB", "RAM001", new BigDecimal("65.00"), HardwareType.RAM, 20));
        listOfHardware.add(new Hardware(null, "Samsung SSD 1TB", "SSD001", new BigDecimal("90.00"), HardwareType.STORAGE, 8
        ));
    }

    @Override
    public List<Hardware> findAll() {
        return listOfHardware;
    }

    @Override
    public Optional<Hardware> findBySifra(String sifra) {

        return listOfHardware.stream()
                .filter(hardware -> hardware.getSifra().equals(sifra))
                .findFirst();
    }

    @Override
    public void save(Hardware hardware) {
        hardware.setSifra("HW" + (listOfHardware.size() + 1));
        listOfHardware.add(hardware);
    }

    @Override
    public Optional<Hardware> update(String sifra, Hardware hardware) {
        Optional<Hardware> existingHardware = findBySifra(sifra);

        if (existingHardware.isPresent()) {
            Hardware existing = existingHardware.get();

            existing.setNaziv(hardware.getNaziv());
            existing.setCijena(hardware.getCijena());
            existing.setTip(hardware.getTip());
            existing.setKolicina(hardware.getKolicina());

            return Optional.of(existing);
        }

        return Optional.empty();
    }

    @Override
    public boolean hardwareBySifraExists(String sifra) {
        return findBySifra(sifra).isPresent();
    }

    @Override
    public boolean deleteBySifra(String sifra) {
        if (hardwareBySifraExists(sifra)) {
            listOfHardware.removeIf(hardware ->
                    hardware.getSifra().equals(sifra));
            return true;
        }
        return false;
    }
}
