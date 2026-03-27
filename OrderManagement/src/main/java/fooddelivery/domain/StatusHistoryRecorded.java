package fooddelivery.domain;

import fooddelivery.domain.*;
import fooddelivery.infra.AbstractEvent;
import java.time.LocalDate;
import java.util.*;
import lombok.*;

//<<< DDD / Domain Event
@Data
@ToString
public class StatusHistoryRecorded extends AbstractEvent {

    private Long historyId;
    private OrderId orderId;
    private OrderStatus status;
    private Date changedAt;
    private String changeReason;

    public StatusHistoryRecorded(OrderStatusHistory aggregate) {
        super(aggregate);
    }

    public StatusHistoryRecorded() {
        super();
    }
}
//>>> DDD / Domain Event
