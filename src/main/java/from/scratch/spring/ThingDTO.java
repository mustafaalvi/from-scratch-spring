package from.scratch.spring;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ThingDTO {

    @NotBlank(message = "Family name is required")
    private String familyName;

    @NotBlank(message = "Given name is required")
    private String givenName;

    @NotNull(message = "Gender is required")
    private Thing.Gender gender;
}
