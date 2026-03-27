package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class RecordStatusHistoryCommand {

    private OrderId orderId;
    private OrderStatus status;
    private String changeReason;
}
