package hr.algebra.hardware.domain;
import jakarta.persistence.*;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Hardware")
public class Hardware {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String naziv;

    private String sifra;

    private BigDecimal cijena;

    @ManyToOne
    @JoinColumn(name = "type_id")
    private Type tip;

    private Integer kolicina;

}
