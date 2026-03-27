package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class AcceptOrderViewCommand {

    private Long orderId;
    private CookingOrderId cookingOrderId;
}
