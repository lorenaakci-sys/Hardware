package hr.algebra.hardware.domain;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hardware {

    private Long Id;
    private String naziv;
    private String sifra;
    private BigDecimal cijena;
    private HardwareType tip;
    private Integer kolicina;

}
