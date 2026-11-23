package hr.algebra.hardware.domain;
import lombok.Data;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class Hardware {

    private String naziv;
    private String sifra;
    private BigDecimal cijena;
    private HardwareType tip;
    private Integer kolicina;

}
