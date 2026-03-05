package from.scratch.spring;

import lombok.Data;

@Data
public class ThingDTO {

    private String familyName;
    private String givenName;
    private Thing.Gender gender;
}
