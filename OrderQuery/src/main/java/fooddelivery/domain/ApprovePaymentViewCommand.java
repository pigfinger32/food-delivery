package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class ApprovePaymentViewCommand {

    private Long paymentId;
    private Long orderId;
    private Double paymentAmount;
    private Date paymentApprovedAt;
}
