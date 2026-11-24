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
}