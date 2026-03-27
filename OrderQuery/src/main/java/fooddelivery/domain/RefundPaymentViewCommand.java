package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class RefundPaymentViewCommand {

    private Long paymentId;
    private Date paymentRefundedAt;
}
