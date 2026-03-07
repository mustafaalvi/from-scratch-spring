package from.scratch.spring;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "things")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Thing {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String familyName;
    private String givenName;

    // Demographics
    @Enumerated(EnumType.STRING)
    private Gender gender;

    public enum Gender {
        MALE, FEMALE, OTHER, UNKNOWN
    }
}
