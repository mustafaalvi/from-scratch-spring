package from.scratch.spring;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
public class ErrorResponseDTO {

    private int status;
    private String message;
    private Map<String, String> validationErrors;
    private LocalDateTime timestamp;

}
