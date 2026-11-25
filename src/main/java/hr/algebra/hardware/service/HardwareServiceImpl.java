package hr.algebra.hardware.service;
import hr.algebra.hardware.domain.Hardware;
import hr.algebra.hardware.dto.HardwareDTO;
import hr.algebra.hardware.repository.HardwareRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class HardwareServiceImpl implements HardwareService {

    private HardwareRepository hardwareRepository;

    @Override
    public List<HardwareDTO> getAllHardware() {
        return hardwareRepository.findAll().stream()
                .map(this::convertHardwareToHardwareDto)
                .toList();
    }

    private HardwareDTO convertHardwareToHardwareDto(Hardware hardware) {
        return new HardwareDTO(
                hardware.getNaziv(),
                hardware.getCijena(),
                hardware.getTip(),
                hardware.getKolicina()
        );
    }

    @Override
    public HardwareDTO addHardware(HardwareDTO hardwareDTO) {
        Hardware hardware = new Hardware(
                hardwareDTO.getNaziv(),
                null,
                hardwareDTO.getCijena(),
                hardwareDTO.getTip(),
                hardwareDTO.getKolicina()
        );

        hardwareRepository.save(hardware);

        return convertHardwareToHardwareDTO(hardware);
    }

    @Override
    public HardwareDTO updateHardware(String sifra, HardwareDTO hardwareDTO) {
        Hardware hardware = hardwareRepository.findBySifra(sifra)
                .orElseThrow(() -> new RuntimeException("Hardware not found"));

        hardware.setNaziv(hardwareDTO.getNaziv());
        hardware.setCijena(hardwareDTO.getCijena());
        hardware.setTip(hardwareDTO.getTip());
        hardware.setKolicina(hardwareDTO.getKolicina());

        hardwareRepository.update(sifra, hardware);

        return convertHardwareToHardwareDTO(hardware);
    }

    @Override
    public void deleteHardware(String sifra) {
        hardwareRepository.deleteBySifra(sifra);
    }

    private HardwareDTO convertHardwareToHardwareDTO(Hardware hardware) {
        return new HardwareDTO(
                hardware.getNaziv(),
                hardware.getCijena(),
                hardware.getTip(),
                hardware.getKolicina()
        );
    }
}