package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class StartDeliveryViewCommand {

    private Long orderId;
    private Long deliveryId;
    private Long riderId;
    private Date deliveryStartedAt;
}
