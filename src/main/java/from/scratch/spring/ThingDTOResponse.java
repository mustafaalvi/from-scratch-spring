package from.scratch.spring;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ThingDTOResponse {

    private String id;
    private String familyName;
    private String givenName;
    private Thing.Gender gender;
}
