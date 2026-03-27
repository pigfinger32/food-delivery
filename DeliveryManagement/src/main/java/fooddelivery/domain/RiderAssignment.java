package fooddelivery.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import fooddelivery.DeliveryManagementApplication;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;

@Entity
@Table(name = "RiderAssignment_table")
@Data
//<<< DDD / Aggregate Root
public class RiderAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long assignmentId;

    private DeliveryId deliveryId;

    private Date assignedAt;

    private AssignmentStatus status;

    private RiderInfo riderInfo;

    public static RiderAssignmentRepository repository() {
        RiderAssignmentRepository riderAssignmentRepository = DeliveryManagementApplication.applicationContext.getBean(
            RiderAssignmentRepository.class
        );
        return riderAssignmentRepository;
    }

    //<<< Clean Arch / Port Method
    public void assignRider(AssignRiderCommand assignRiderCommand) {
        //implement business logic here:

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
