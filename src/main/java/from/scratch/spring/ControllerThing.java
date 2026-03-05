package from.scratch.spring;

import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Random;
import java.util.UUID;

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

    @DeleteMapping("/thing/{id}")
    public ResponseEntity<Void> deleteThingById(@PathVariable String id){
        serviceThing.deleteThing(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/thing")
    public ResponseEntity<ThingDTOResponse> createThing(@RequestBody ThingDTO newThing){
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceThing.createThing(newThing));
    }


}
