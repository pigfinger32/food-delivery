package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class FinishCookingCommand {

    private Long cookingProcessId;
    private Long storeOwnerId;
}
