package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class CompleteOrderViewCommand {

    private Long orderId;
    private Date orderCompletedAt;
    private OrderViewStatus orderStatus;
}
