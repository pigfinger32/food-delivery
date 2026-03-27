package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class StartCookingCommand {

    private Long cookingProcessId;
    private Long storeOwnerId;
}
