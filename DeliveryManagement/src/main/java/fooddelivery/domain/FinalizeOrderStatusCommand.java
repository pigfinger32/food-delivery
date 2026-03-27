package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class FinalizeOrderStatusCommand {

    private Long deliveryId;
    private OrderId orderId;
}
