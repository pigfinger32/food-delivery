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
@Table(name = "DeliveryView_table")
@Data
//<<< DDD / Aggregate Root
public class DeliveryView {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long orderId;

    private DeliveryViewStatus deliveryStatus;

    private Long riderId;

    private Date deliveryStartedAt;

    private Date deliveryCompletedAt;

    private DeliveryId deliveryId;

    public static DeliveryViewRepository repository() {
        DeliveryViewRepository deliveryViewRepository = OrderQueryApplication.applicationContext.getBean(
            DeliveryViewRepository.class
        );
        return deliveryViewRepository;
    }

    //<<< Clean Arch / Port Method
    public void completeDeliveryView(
        CompleteDeliveryViewCommand completeDeliveryViewCommand
    ) {
        //implement business logic here:

        DeliveryCompleted deliveryCompleted = new DeliveryCompleted(this);
        deliveryCompleted.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void startDeliveryView(
        StartDeliveryViewCommand startDeliveryViewCommand
    ) {
        //implement business logic here:

        DeliveryStarted deliveryStarted = new DeliveryStarted(this);
        deliveryStarted.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method

    //<<< Clean Arch / Port Method
    public static void syncDeliveryStartedToQuery(
        DeliveryStarted deliveryStarted
    ) {
        //implement business logic here:

        /** Example 1:  new item 
        DeliveryView deliveryView = new DeliveryView();
        repository().save(deliveryView);

        DeliveryStarted deliveryStarted = new DeliveryStarted(deliveryView);
        deliveryStarted.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if deliveryStarted.cookingOrderIdorderId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<Long, Object> deliveryMap = mapper.convertValue(deliveryStarted.getCookingOrderId(), Map.class);
        // Map<Long, Object> deliveryMap = mapper.convertValue(deliveryStarted.getOrderId(), Map.class);

        repository().findById(deliveryStarted.get???()).ifPresent(deliveryView->{
            
            deliveryView // do something
            repository().save(deliveryView);

            DeliveryStarted deliveryStarted = new DeliveryStarted(deliveryView);
            deliveryStarted.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void syncDeliveryCompletedToQuery(
        DeliveryCompleted deliveryCompleted
    ) {
        //implement business logic here:

        /** Example 1:  new item 
        DeliveryView deliveryView = new DeliveryView();
        repository().save(deliveryView);

        OrderCompleted orderCompleted = new OrderCompleted(deliveryView);
        orderCompleted.publishAfterCommit();
        DeliveryCompleted deliveryCompleted = new DeliveryCompleted(deliveryView);
        deliveryCompleted.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if deliveryCompleted.cookingOrderIdorderId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<Long, Object> deliveryMap = mapper.convertValue(deliveryCompleted.getCookingOrderId(), Map.class);
        // Map<Long, Object> deliveryMap = mapper.convertValue(deliveryCompleted.getOrderId(), Map.class);

        repository().findById(deliveryCompleted.get???()).ifPresent(deliveryView->{
            
            deliveryView // do something
            repository().save(deliveryView);

            OrderCompleted orderCompleted = new OrderCompleted(deliveryView);
            orderCompleted.publishAfterCommit();
            DeliveryCompleted deliveryCompleted = new DeliveryCompleted(deliveryView);
            deliveryCompleted.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
