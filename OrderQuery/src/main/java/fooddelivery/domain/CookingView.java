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
@Table(name = "CookingView_table")
@Data
//<<< DDD / Aggregate Root
public class CookingView {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long orderId;

    private CookingViewStatus cookingStatus;

    private Date cookingStartedAt;

    private Date cookingFinishedAt;

    private CookingOrderId cookingOrderId;

    public static CookingViewRepository repository() {
        CookingViewRepository cookingViewRepository = OrderQueryApplication.applicationContext.getBean(
            CookingViewRepository.class
        );
        return cookingViewRepository;
    }

    //<<< Clean Arch / Port Method
    public void finishCookingView(
        FinishCookingViewCommand finishCookingViewCommand
    ) {
        //implement business logic here:

        CookFinished cookFinished = new CookFinished(this);
        cookFinished.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void startCookingView(
        StartCookingViewCommand startCookingViewCommand
    ) {
        //implement business logic here:

        CookStarted cookStarted = new CookStarted(this);
        cookStarted.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void acceptOrderView(AcceptOrderViewCommand acceptOrderViewCommand) {
        //implement business logic here:

        OrderAccepted orderAccepted = new OrderAccepted(this);
        orderAccepted.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method

    //<<< Clean Arch / Port Method
    public static void syncCookFinishedToView(CookFinished cookFinished) {
        //implement business logic here:

        /** Example 1:  new item 
        CookingView cookingView = new CookingView();
        repository().save(cookingView);

        CookFinished cookFinished = new CookFinished(cookingView);
        cookFinished.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if cookFinished.cookingOrderIddeliveryId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<Long, Object> cookingProcessMap = mapper.convertValue(cookFinished.getCookingOrderId(), Map.class);
        // Map<Long, Object> cookingProcessMap = mapper.convertValue(cookFinished.getDeliveryId(), Map.class);

        repository().findById(cookFinished.get???()).ifPresent(cookingView->{
            
            cookingView // do something
            repository().save(cookingView);

            CookFinished cookFinished = new CookFinished(cookingView);
            cookFinished.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void syncOrderAcceptedToView(OrderAccepted orderAccepted) {
        //implement business logic here:

        /** Example 1:  new item 
        CookingView cookingView = new CookingView();
        repository().save(cookingView);

        OrderAccepted orderAccepted = new OrderAccepted(cookingView);
        orderAccepted.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if orderAccepted.orderId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<Long, Object> cookingOrderMap = mapper.convertValue(orderAccepted.getOrderId(), Map.class);

        repository().findById(orderAccepted.get???()).ifPresent(cookingView->{
            
            cookingView // do something
            repository().save(cookingView);

            OrderAccepted orderAccepted = new OrderAccepted(cookingView);
            orderAccepted.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void syncCookStartedToView(CookStarted cookStarted) {
        //implement business logic here:

        /** Example 1:  new item 
        CookingView cookingView = new CookingView();
        repository().save(cookingView);

        CookStarted cookStarted = new CookStarted(cookingView);
        cookStarted.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if cookStarted.cookingOrderIddeliveryId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<Long, Object> cookingProcessMap = mapper.convertValue(cookStarted.getCookingOrderId(), Map.class);
        // Map<Long, Object> cookingProcessMap = mapper.convertValue(cookStarted.getDeliveryId(), Map.class);

        repository().findById(cookStarted.get???()).ifPresent(cookingView->{
            
            cookingView // do something
            repository().save(cookingView);

            CookStarted cookStarted = new CookStarted(cookingView);
            cookStarted.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
