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
@Table(name = "OrderView_table")
@Data
//<<< DDD / Aggregate Root
public class OrderView {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private OrderId orderId;

    private Long customerId;

    private OrderViewStatus orderStatus;

    private Date orderCreatedAt;

    private Date orderCancelledAt;

    private Date orderCompletedAt;

    public static OrderViewRepository repository() {
        OrderViewRepository orderViewRepository = OrderQueryApplication.applicationContext.getBean(
            OrderViewRepository.class
        );
        return orderViewRepository;
    }

    //<<< Clean Arch / Port Method
    public void registerOrderView(
        RegisterOrderViewCommand registerOrderViewCommand
    ) {
        //implement business logic here:

        OrderPlaced orderPlaced = new OrderPlaced(this);
        orderPlaced.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void completeOrderView(
        CompleteOrderViewCommand completeOrderViewCommand
    ) {
        //implement business logic here:

        OrderCompleted orderCompleted = new OrderCompleted(this);
        orderCompleted.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void cancelOrderView(CancelOrderViewCommand cancelOrderViewCommand) {
        //implement business logic here:

        OrderCancelled orderCancelled = new OrderCancelled(this);
        orderCancelled.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method

    //<<< Clean Arch / Port Method
    public static void syncOrderCompletedToView(OrderCompleted orderCompleted) {
        //implement business logic here:

        /** Example 1:  new item 
        OrderView orderView = new OrderView();
        repository().save(orderView);

        OrderCompleted orderCompleted = new OrderCompleted(orderView);
        orderCompleted.publishAfterCommit();
        */

        /** Example 2:  finding and process
        

        repository().findById(orderCompleted.get???()).ifPresent(orderView->{
            
            orderView // do something
            repository().save(orderView);

            OrderCompleted orderCompleted = new OrderCompleted(orderView);
            orderCompleted.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void syncOrderCancelledToView(OrderCancelled orderCancelled) {
        //implement business logic here:

        /** Example 1:  new item 
        OrderView orderView = new OrderView();
        repository().save(orderView);

        OrderCancelled orderCancelled = new OrderCancelled(orderView);
        orderCancelled.publishAfterCommit();
        */

        /** Example 2:  finding and process
        

        repository().findById(orderCancelled.get???()).ifPresent(orderView->{
            
            orderView // do something
            repository().save(orderView);

            OrderCancelled orderCancelled = new OrderCancelled(orderView);
            orderCancelled.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void syncOrderViewPolicy(OrderPlaced orderPlaced) {
        //implement business logic here:

        /** Example 1:  new item 
        OrderView orderView = new OrderView();
        repository().save(orderView);

        OrderPlaced orderPlaced = new OrderPlaced(orderView);
        orderPlaced.publishAfterCommit();
        */

        /** Example 2:  finding and process
        

        repository().findById(orderPlaced.get???()).ifPresent(orderView->{
            
            orderView // do something
            repository().save(orderView);

            OrderPlaced orderPlaced = new OrderPlaced(orderView);
            orderPlaced.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
