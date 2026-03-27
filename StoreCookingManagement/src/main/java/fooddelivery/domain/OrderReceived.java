package fooddelivery.domain;

import fooddelivery.domain.*;
import fooddelivery.infra.AbstractEvent;
import java.time.LocalDate;
import java.util.*;
import lombok.*;

//<<< DDD / Domain Event
@Data
@ToString
public class OrderReceived extends AbstractEvent {

    private Long cookingOrderId;
    private OrderId orderId;
    private Long storeId;
    private CookingStatus status;
    private Date createdAt;

    public OrderReceived(CookingOrder aggregate) {
        super(aggregate);
    }

    public OrderReceived() {
        super();
    }
}
//>>> DDD / Domain Event
