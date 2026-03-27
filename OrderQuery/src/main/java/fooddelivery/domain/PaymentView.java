package fooddelivery.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import fooddelivery.OrderQueryApplication;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;

@Entity
@Table(name = "PaymentView_table")
@Data
//<<< DDD / Aggregate Root
public class PaymentView {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long paymentId;

    private OrderId orderId;

    private PaymentViewStatus paymentStatus;

    private Date paymentApprovedAt;

    private Date paymentRefundedAt;

    private Double paymentAmount;

    public static PaymentViewRepository repository() {
        PaymentViewRepository paymentViewRepository = OrderQueryApplication.applicationContext.getBean(
            PaymentViewRepository.class
        );
        return paymentViewRepository;
    }

    //<<< Clean Arch / Port Method
    public void approvePaymentView(
        ApprovePaymentViewCommand approvePaymentViewCommand
    ) {
        //implement business logic here:

        PaymentApproved paymentApproved = new PaymentApproved(this);
        paymentApproved.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void refundPaymentView(
        RefundPaymentViewCommand refundPaymentViewCommand
    ) {
        //implement business logic here:

        PaymentRefunded paymentRefunded = new PaymentRefunded(this);
        paymentRefunded.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method

    //<<< Clean Arch / Port Method
    public static void paymentRequestPolicy(OrderPlaced orderPlaced) {
        //implement business logic here:

        /** Example 1:  new item 
        PaymentView paymentView = new PaymentView();
        repository().save(paymentView);

        PaymentApproved paymentApproved = new PaymentApproved(paymentView);
        paymentApproved.publishAfterCommit();
        */

        /** Example 2:  finding and process
        

        repository().findById(orderPlaced.get???()).ifPresent(paymentView->{
            
            paymentView // do something
            repository().save(paymentView);

            PaymentApproved paymentApproved = new PaymentApproved(paymentView);
            paymentApproved.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void refundRequestPolicy(OrderCancelled orderCancelled) {
        //implement business logic here:

        /** Example 1:  new item 
        PaymentView paymentView = new PaymentView();
        repository().save(paymentView);

        PaymentRefunded paymentRefunded = new PaymentRefunded(paymentView);
        paymentRefunded.publishAfterCommit();
        */

        /** Example 2:  finding and process
        

        repository().findById(orderCancelled.get???()).ifPresent(paymentView->{
            
            paymentView // do something
            repository().save(paymentView);

            PaymentRefunded paymentRefunded = new PaymentRefunded(paymentView);
            paymentRefunded.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
