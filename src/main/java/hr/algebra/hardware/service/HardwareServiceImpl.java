package hr.algebra.hardware.service;
import hr.algebra.hardware.domain.Hardware;
import hr.algebra.hardware.repository.HardwareRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HardwareServiceImpl implements HardwareService {

    private final HardwareRepository hardwareRepository;

    public HardwareServiceImpl(HardwareRepository hardwareRepository) {
        this.hardwareRepository = hardwareRepository;
    }

    @Override
    public List<Hardware> getAllHardware() {

        return hardwareRepository.findAll();

    }
}