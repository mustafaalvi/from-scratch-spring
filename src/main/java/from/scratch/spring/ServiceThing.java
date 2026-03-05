package from.scratch.spring;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceThing {

    private final ThingRepository thingRepository;

    public String getThing(){
        return "Hello, I am a thing you got.";
    }

    public ThingDTOResponse getThingById(String id){
        Thing result = thingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found: " + id));
        return toResponse(result);

    }

    public List<ThingDTOResponse> getAllThings(){
        return thingRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public void deleteThing(String id){
        thingRepository.deleteById(id);
    }

    public ThingDTOResponse createThing(ThingDTO thing){
        Thing saved = thingRepository.save(toEntity(thing));
        return toResponse(saved);
    }

    private Thing toEntity(ThingDTO dto){
        return Thing.builder()
                .gender(dto.getGender())
                .givenName(dto.getGivenName())
                .familyName(dto.getFamilyName())
                .build();
    }

    private ThingDTOResponse toResponse(Thing thing){
        return ThingDTOResponse.builder()
                .id(thing.getId())
                .gender(thing.getGender())
                .familyName(thing.getFamilyName())
                .givenName(thing.getGivenName())
                .build();
    }


}
