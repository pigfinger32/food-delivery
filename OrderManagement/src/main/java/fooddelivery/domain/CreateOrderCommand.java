package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class CreateOrderCommand {

    private Long customerId;
    private CustomerProfile customerProfile;
    private List<OrderItem> orderItems;
    private Double totalAmount;
}
