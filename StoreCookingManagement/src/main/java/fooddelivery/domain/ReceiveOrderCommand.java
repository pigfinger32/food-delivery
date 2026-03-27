package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class ReceiveOrderCommand {

    private OrderId orderId;
    private Long storeId;
}
