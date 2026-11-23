package hr.algebra.hardware.controller;
import hr.algebra.hardware.domain.Hardware;
import hr.algebra.hardware.service.HardwareService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/hardware")
public class HardwareController {

    private final HardwareService hardwareService;

    public HardwareController(HardwareService hardwareService) {
        this.hardwareService = hardwareService;
    }

    @GetMapping
    public List<Hardware> getAllHardware() {
        return hardwareService.getAllHardware();
    }
}
