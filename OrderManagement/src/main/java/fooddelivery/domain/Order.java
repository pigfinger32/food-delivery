package fooddelivery.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import fooddelivery.OrderManagementApplication;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Order_table")
@Data
//<<< DDD / Aggregate Root
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long orderId;

    private Long customerId;

    private OrderStatus status;

    private Date createdAt;

    private Date updatedAt;

    private String paymentId;

    private String paymentStatus;

    @ElementCollection
    private List<OrderItem> orderItems;

    private Double totalAmount;

    private String cancelReason;

    private CustomerProfile customerProfile;

    public static OrderRepository repository() {
        OrderRepository orderRepository = OrderManagementApplication.applicationContext.getBean(
            OrderRepository.class
        );
        return orderRepository;
    }

    //<<< Clean Arch / Port Method
    public void updateOrderStatus(
        UpdateOrderStatusCommand updateOrderStatusCommand
    ) {
        //implement business logic here:

        OrderStatusUpdated orderStatusUpdated = new OrderStatusUpdated(this);
        orderStatusUpdated.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void cancelOrder(CancelOrderCommand cancelOrderCommand) {
        //implement business logic here:

        OrderCancelled orderCancelled = new OrderCancelled(this);
        orderCancelled.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void createOrder(CreateOrderCommand createOrderCommand) {
        //implement business logic here:

        OrderPlaced orderPlaced = new OrderPlaced(this);
        orderPlaced.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void completeOrder(CompleteOrderCommand completeOrderCommand) {
        //implement business logic here:

        OrderCompleted orderCompleted = new OrderCompleted(this);
        orderCompleted.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void confirmOrder(ConfirmOrderCommand confirmOrderCommand) {
        //implement business logic here:

    }

    //>>> Clean Arch / Port Method

    //<<< Clean Arch / Port Method
    public static void finalizeOrderPolicy(
        DeliveryCompleted deliveryCompleted
    ) {
        //implement business logic here:

        /** Example 1:  new item 
        Order order = new Order();
        repository().save(order);

        OrderCompleted orderCompleted = new OrderCompleted(order);
        orderCompleted.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if deliveryCompleted.cookingOrderIdorderId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<Long, Object> deliveryMap = mapper.convertValue(deliveryCompleted.getCookingOrderId(), Map.class);
        // Map<Long, Object> deliveryMap = mapper.convertValue(deliveryCompleted.getOrderId(), Map.class);

        repository().findById(deliveryCompleted.get???()).ifPresent(order->{
            
            order // do something
            repository().save(order);

            OrderCompleted orderCompleted = new OrderCompleted(order);
            orderCompleted.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
