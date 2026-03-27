package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class UpdateOrderStatusCommand {

    private Long orderId;
    private OrderStatus status;
}
