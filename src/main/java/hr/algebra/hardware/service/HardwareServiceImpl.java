package hr.algebra.hardware.service;

import hr.algebra.hardware.domain.Hardware;
import hr.algebra.hardware.domain.Type;
import hr.algebra.hardware.dto.HardwareDTO;
import hr.algebra.hardware.repository.SpringDataHardwareRepository;
import hr.algebra.hardware.repository.SpringDataTypeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class HardwareServiceImpl implements HardwareService {

    private SpringDataHardwareRepository hardwareRepository;
    private SpringDataTypeRepository typeRepository;

    @Override
    public List<HardwareDTO> getAllHardware() {
        return hardwareRepository.findAll().stream()
                .map(this::convertHardwareToHardwareDTO)
                .toList();
    }

    @Override
    public HardwareDTO addHardware(HardwareDTO hardwareDTO) {
        Type type = typeRepository.findByNaziv(hardwareDTO.getTip().name())
                .orElseThrow(() -> new RuntimeException("Type not found"));

        Hardware hardware = new Hardware(
                null,
                hardwareDTO.getNaziv(),
                null,
                hardwareDTO.getCijena(),
                type,
                hardwareDTO.getKolicina()
        );

        hardware.setSifra("HW" + (hardwareRepository.count() + 1));

        hardwareRepository.save(hardware);

        return convertHardwareToHardwareDTO(hardware);
    }

    @Override
    public HardwareDTO updateHardware(String sifra, HardwareDTO hardwareDTO) {
        Hardware hardware = hardwareRepository.findBySifra(sifra)
                .orElseThrow(() -> new RuntimeException("Hardware not found"));

        Type type = typeRepository.findByNaziv(hardwareDTO.getTip().name())
                .orElseThrow(() -> new RuntimeException("Type not found"));

        hardware.setNaziv(hardwareDTO.getNaziv());
        hardware.setCijena(hardwareDTO.getCijena());
        hardware.setTip(type);
        hardware.setKolicina(hardwareDTO.getKolicina());

        hardwareRepository.save(hardware);

        return convertHardwareToHardwareDTO(hardware);
    }

    @Override
    public void deleteHardware(String sifra) {
        Hardware hardware = hardwareRepository.findBySifra(sifra)
                .orElseThrow(() -> new RuntimeException("Hardware not found"));

        hardwareRepository.delete(hardware);
    }

    private HardwareDTO convertHardwareToHardwareDTO(Hardware hardware) {
        return new HardwareDTO(
                hardware.getNaziv(),
                hardware.getCijena(),
                hr.algebra.hardware.domain.HardwareType.valueOf(hardware.getTip().getNaziv()),
                hardware.getKolicina()
        );
    }
}