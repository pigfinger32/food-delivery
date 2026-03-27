package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class RegisterOrderViewCommand {

    private Long orderId;
    private Long customerId;
    private Date orderCreatedAt;
    private OrderViewStatus orderStatus;
}
