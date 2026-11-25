package hr.algebra.hardware.controller;
import hr.algebra.hardware.dto.HardwareDTO;
import hr.algebra.hardware.service.HardwareService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hardware")
public class HardwareController {

    private final HardwareService hardwareService;

    public HardwareController(HardwareService hardwareService) {
        this.hardwareService = hardwareService;
    }

    @GetMapping
    public List<HardwareDTO> getAllHardware() {
        return hardwareService.getAllHardware();
    }

    @PostMapping
    public HardwareDTO addHardware(@Valid @RequestBody HardwareDTO hardwareDTO) {
        return hardwareService.addHardware(hardwareDTO);
    }

    @PutMapping("/{sifra}")
    public HardwareDTO updateHardware(
            @PathVariable String sifra,
            @Valid @RequestBody HardwareDTO hardwareDTO) {
        return hardwareService.updateHardware(sifra, hardwareDTO);
    }

    @DeleteMapping("/{sifra}")
    public void deleteHardware(@PathVariable String sifra) {
        hardwareService.deleteHardware(sifra);
    }
}
