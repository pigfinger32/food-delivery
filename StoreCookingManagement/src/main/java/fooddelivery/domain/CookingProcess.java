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
@Table(name = "CookingProcess_table")
@Data
//<<< DDD / Aggregate Root
public class CookingProcess {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long cookingProcessId;

    private CookingOrderId cookingOrderId;

    private Date startedAt;

    private Date finishedAt;

    private ProcessStep processStatus;

    private Long storeOwnerId;

    private Boolean deliveryCalled;

    private Date deliveryCalledAt;

    private Date createdAt;

    private Date updatedAt;

    private DeliveryId deliveryId;

    public static CookingProcessRepository repository() {
        CookingProcessRepository cookingProcessRepository = StoreCookingManagementApplication.applicationContext.getBean(
            CookingProcessRepository.class
        );
        return cookingProcessRepository;
    }

    //<<< Clean Arch / Port Method
    public void startCooking(StartCookingCommand startCookingCommand) {
        //implement business logic here:

        CookStarted cookStarted = new CookStarted(this);
        cookStarted.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public void finishCooking(FinishCookingCommand finishCookingCommand) {
        //implement business logic here:

        CookFinished cookFinished = new CookFinished(this);
        cookFinished.publishAfterCommit();
    }

    //>>> Clean Arch / Port Method

    //<<< Clean Arch / Port Method
    public static void startCookingProcess(OrderAccepted orderAccepted) {
        //implement business logic here:

        /** Example 1:  new item 
        CookingProcess cookingProcess = new CookingProcess();
        repository().save(cookingProcess);

        CookStarted cookStarted = new CookStarted(cookingProcess);
        cookStarted.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if orderAccepted.orderId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<Long, Object> cookingOrderMap = mapper.convertValue(orderAccepted.getOrderId(), Map.class);

        repository().findById(orderAccepted.get???()).ifPresent(cookingProcess->{
            
            cookingProcess // do something
            repository().save(cookingProcess);

            CookStarted cookStarted = new CookStarted(cookingProcess);
            cookStarted.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
