package fooddelivery.domain;

import fooddelivery.domain.*;
import fooddelivery.infra.AbstractEvent;
import java.time.LocalDate;
import java.util.*;
import lombok.*;

//<<< DDD / Domain Event
@Data
@ToString
public class DeliveryStarted extends AbstractEvent {

    private Long orderId;
    private Long deliveryId;
    private Long riderId;
    private Date deliveryStartedAt;
    private DeliveryViewStatus deliveryStatus;

    public DeliveryStarted(DeliveryView aggregate) {
        super(aggregate);
    }

    public DeliveryStarted() {
        super();
    }
}
//>>> DDD / Domain Event
