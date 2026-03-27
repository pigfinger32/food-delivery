package fooddelivery.domain;

import fooddelivery.domain.*;
import fooddelivery.infra.AbstractEvent;
import java.time.LocalDate;
import java.util.*;
import lombok.*;

//<<< DDD / Domain Event
@Data
@ToString
public class OrderCompleted extends AbstractEvent {

    private Long orderId;
    private Date orderCompletedAt;
    private OrderViewStatus orderStatus;

    public OrderCompleted(OrderView aggregate) {
        super(aggregate);
    }

    public OrderCompleted() {
        super();
    }
}
//>>> DDD / Domain Event
