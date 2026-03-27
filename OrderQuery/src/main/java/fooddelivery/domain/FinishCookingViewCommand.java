package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class FinishCookingViewCommand {

    private Long orderId;
    private Date cookingFinishedAt;
}
