package hr.algebra.hardware.dto;
import hr.algebra.hardware.domain.HardwareType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class HardwareDTO {

    @NotBlank(message = "Naziv ne može biti prazan.")
    private String naziv;

    @NotNull(message = "Cijena ne može biti prazna.")
    @Positive(message = "Cijena mora biti pozitivna.")
    private BigDecimal cijena;

    @NotNull(message = "Tip ne može biti prazan.")
    private HardwareType tip;

    @NotNull(message = "Količina ne može biti prazna.")
    @PositiveOrZero(message = "Količina mora biti veća ili jednaka nuli.")
    private Integer kolicina;
}