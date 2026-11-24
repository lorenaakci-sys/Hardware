package hr.algebra.hardware.dto;
import hr.algebra.hardware.domain.HardwareType;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class HardwareDTO {

    private String naziv;
    private BigDecimal cijena;
    private HardwareType tip;
    private Integer kolicina;
}