package from.scratch.spring;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ControllerThing {

    @Autowired
    ServiceThing serviceThing;

    @RequestMapping(value="/rawthing", method= RequestMethod.GET)
    public String getRawThing() {
        return serviceThing.getThing();
    }

    @GetMapping("/thing")
    public ResponseEntity<List<ThingDTOResponse>> getAllThings(){
        List<ThingDTOResponse> serviceResponse = serviceThing.getAllThings();
        return ResponseEntity.ok(serviceResponse);
    }

    @RequestMapping(value = "/thing/{id}", method = RequestMethod.GET)
    public ResponseEntity<ThingDTOResponse> getThingById(@PathVariable String id)
    {
        return ResponseEntity.ok(serviceThing.getThingById(id));
    }

    @RequestMapping(value = "/thing/search", method = RequestMethod.GET)
    public ResponseEntity<List<ThingDTOResponse>> searchThings(@RequestParam (required = false) String familyName, @RequestParam (required = false) Thing.Gender gender)
    {
        return ResponseEntity.ok(serviceThing.searchThings(familyName, gender));
    }

    @DeleteMapping("/thing/{id}")
    public ResponseEntity<Void> deleteThingById(@PathVariable String id){
        serviceThing.deleteThing(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/thing")
    public ResponseEntity<ThingDTOResponse> createThing(@Valid @RequestBody ThingDTO newThing){
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceThing.createThing(newThing));
    }


}
