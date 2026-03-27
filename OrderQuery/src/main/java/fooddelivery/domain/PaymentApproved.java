package fooddelivery.domain;

import fooddelivery.domain.*;
import fooddelivery.infra.AbstractEvent;
import java.time.LocalDate;
import java.util.*;
import lombok.*;

//<<< DDD / Domain Event
@Data
@ToString
public class PaymentApproved extends AbstractEvent {

    private Long paymentId;
    private Long orderId;
    private Double paymentAmount;
    private Date paymentApprovedAt;
    private PaymentViewStatus paymentStatus;

    public PaymentApproved(PaymentView aggregate) {
        super(aggregate);
    }

    public PaymentApproved() {
        super();
    }
}
//>>> DDD / Domain Event
