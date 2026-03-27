package fooddelivery.domain;

import fooddelivery.domain.*;
import fooddelivery.infra.AbstractEvent;
import java.util.*;
import lombok.*;

@Data
@ToString
public class PaymentApproved extends AbstractEvent {

    private Long paymentId;
    private Long orderId;
    private Double paymentAmount;
    private Date paymentApprovedAt;
    private Object paymentStatus;
}
