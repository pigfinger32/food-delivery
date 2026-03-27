package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class StartDeliveryCommand {

    private Long deliveryId;
    private Long riderId;
    private OrderId orderId;
    private CookingOrderId cookingOrderId;
}
