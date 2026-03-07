package from.scratch.spring;

public class ThingNotFoundException extends RuntimeException{

    public ThingNotFoundException(String id){
        super("Thing not found with id: " + id);
    }

}
