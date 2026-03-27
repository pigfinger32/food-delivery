package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class CancelOrderViewCommand {

    private Long orderId;
    private Date orderCancelledAt;
    private OrderViewStatus orderStatus;
}
