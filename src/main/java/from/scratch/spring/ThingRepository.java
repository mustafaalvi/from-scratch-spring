package from.scratch.spring;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ThingRepository extends JpaRepository<Thing, String> {

     List<Thing> findByFamilyName(String familyName);

     List<Thing> findByGender(Thing.Gender gender);

     List<Thing> findByFamilyNameAndGender(String familyName, Thing.Gender gender);


}
