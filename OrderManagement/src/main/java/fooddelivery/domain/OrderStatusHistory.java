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
@Table(name = "OrderStatusHistory_table")
@Data
//<<< DDD / Aggregate Root
public class OrderStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long historyId;

    private OrderId orderId;

    private OrderStatus status;

    private Date changedAt;

    private String changeReason;

    public static OrderStatusHistoryRepository repository() {
        OrderStatusHistoryRepository orderStatusHistoryRepository = OrderManagementApplication.applicationContext.getBean(
            OrderStatusHistoryRepository.class
        );
        return orderStatusHistoryRepository;
    }

    //<<< Clean Arch / Port Method
    public void recordStatusHistory(
        RecordStatusHistoryCommand recordStatusHistoryCommand
    ) {
        //implement business logic here:

        StatusHistoryRecorded statusHistoryRecorded = new StatusHistoryRecorded(
            this
        );
        statusHistoryRecorded.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method

    //<<< Clean Arch / Port Method
    public static void recordHistoryOnOrderCompleted(
        OrderCompleted orderCompleted
    ) {
        //implement business logic here:

        /** Example 1:  new item 
        OrderStatusHistory orderStatusHistory = new OrderStatusHistory();
        repository().save(orderStatusHistory);

        StatusHistoryRecorded statusHistoryRecorded = new StatusHistoryRecorded(orderStatusHistory);
        statusHistoryRecorded.publishAfterCommit();
        */

        /** Example 2:  finding and process
        

        repository().findById(orderCompleted.get???()).ifPresent(orderStatusHistory->{
            
            orderStatusHistory // do something
            repository().save(orderStatusHistory);

            StatusHistoryRecorded statusHistoryRecorded = new StatusHistoryRecorded(orderStatusHistory);
            statusHistoryRecorded.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void recordStatusHistoryPolicy(
        OrderStatusUpdated orderStatusUpdated
    ) {
        //implement business logic here:

        /** Example 1:  new item 
        OrderStatusHistory orderStatusHistory = new OrderStatusHistory();
        repository().save(orderStatusHistory);

        StatusHistoryRecorded statusHistoryRecorded = new StatusHistoryRecorded(orderStatusHistory);
        statusHistoryRecorded.publishAfterCommit();
        */

        /** Example 2:  finding and process
        

        repository().findById(orderStatusUpdated.get???()).ifPresent(orderStatusHistory->{
            
            orderStatusHistory // do something
            repository().save(orderStatusHistory);

            StatusHistoryRecorded statusHistoryRecorded = new StatusHistoryRecorded(orderStatusHistory);
            statusHistoryRecorded.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
