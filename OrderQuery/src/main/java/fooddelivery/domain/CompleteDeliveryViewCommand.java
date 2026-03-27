package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class CompleteDeliveryViewCommand {

    private Long orderId;
    private Date deliveryCompletedAt;
}
