package hr.algebra.hardware.service;
import hr.algebra.hardware.dto.HardwareDTO;
import java.util.List;

public interface HardwareService {

    List<HardwareDTO> getAllHardware();

    HardwareDTO addHardware(HardwareDTO hardwareDto);

    HardwareDTO updateHardware(String sifra, HardwareDTO hardwareDto);

    void deleteHardware(String sifra);

}
