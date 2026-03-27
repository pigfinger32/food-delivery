package fooddelivery.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import fooddelivery.StoreCookingManagementApplication;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;

@Entity
@Table(name = "CookingOrder_table")
@Data
//<<< DDD / Aggregate Root
public class CookingOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long cookingOrderId;

    private OrderId orderId;

    private Long storeId;

    private CookingStatus status;

    private Date acceptedAt;

    private String paymentStatus;

    private Date createdAt;

    private Date updatedAt;

    public static CookingOrderRepository repository() {
        CookingOrderRepository cookingOrderRepository = StoreCookingManagementApplication.applicationContext.getBean(
            CookingOrderRepository.class
        );
        return cookingOrderRepository;
    }

    //<<< Clean Arch / Port Method
    public void receiveOrder(ReceiveOrderCommand receiveOrderCommand) {
        //implement business logic here:

        OrderReceived orderReceived = new OrderReceived(this);
        orderReceived.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void acceptOrder(AcceptOrderCommand acceptOrderCommand) {
        //implement business logic here:

        OrderAccepted orderAccepted = new OrderAccepted(this);
        orderAccepted.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method

    //<<< Clean Arch / Port Method
    public static void handlePaymentApproval(PaymentApproved paymentApproved) {
        //implement business logic here:

        /** Example 1:  new item 
        CookingOrder cookingOrder = new CookingOrder();
        repository().save(cookingOrder);

        OrderReceived orderReceived = new OrderReceived(cookingOrder);
        orderReceived.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if paymentApproved.orderId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<Long, Object> paymentViewMap = mapper.convertValue(paymentApproved.getOrderId(), Map.class);

        repository().findById(paymentApproved.get???()).ifPresent(cookingOrder->{
            
            cookingOrder // do something
            repository().save(cookingOrder);

            OrderReceived orderReceived = new OrderReceived(cookingOrder);
            orderReceived.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void acceptOrderOnPaymentApproved(
        PaymentApproved paymentApproved
    ) {
        //implement business logic here:

        /** Example 1:  new item 
        CookingOrder cookingOrder = new CookingOrder();
        repository().save(cookingOrder);

        OrderAccepted orderAccepted = new OrderAccepted(cookingOrder);
        orderAccepted.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if paymentApproved.orderId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<Long, Object> paymentViewMap = mapper.convertValue(paymentApproved.getOrderId(), Map.class);

        repository().findById(paymentApproved.get???()).ifPresent(cookingOrder->{
            
            cookingOrder // do something
            repository().save(cookingOrder);

            OrderAccepted orderAccepted = new OrderAccepted(cookingOrder);
            orderAccepted.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void storeOrderReceptionPolicy(OrderPlaced orderPlaced) {
        //implement business logic here:

        /** Example 1:  new item 
        CookingOrder cookingOrder = new CookingOrder();
        repository().save(cookingOrder);

        OrderReceived orderReceived = new OrderReceived(cookingOrder);
        orderReceived.publishAfterCommit();
        */

        /** Example 2:  finding and process
        

        repository().findById(orderPlaced.get???()).ifPresent(cookingOrder->{
            
            cookingOrder // do something
            repository().save(cookingOrder);

            OrderReceived orderReceived = new OrderReceived(cookingOrder);
            orderReceived.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
