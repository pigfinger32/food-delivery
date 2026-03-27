package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class StartCookingViewCommand {

    private Long orderId;
    private Date cookingStartedAt;
}
