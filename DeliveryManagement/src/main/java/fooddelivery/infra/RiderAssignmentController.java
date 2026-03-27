package fooddelivery.infra;

import fooddelivery.domain.*;
import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//<<< Clean Arch / Inbound Adaptor

@RestController
// @RequestMapping(value="/riderAssignments")
@Transactional
public class RiderAssignmentController {

    @Autowired
    RiderAssignmentRepository riderAssignmentRepository;

    @RequestMapping(
        value = "/riderAssignmentsassignrider",
        method = RequestMethod.POST,
        produces = "application/json;charset=UTF-8"
    )
    public RiderAssignment assignRider(
        HttpServletRequest request,
        HttpServletResponse response,
        @RequestBody AssignRiderCommand assignRiderCommand
    ) throws Exception {
        System.out.println("##### /riderAssignment/assignRider  called #####");
        RiderAssignment riderAssignment = new RiderAssignment();
        riderAssignment.assignRider(assignRiderCommand);
        riderAssignmentRepository.save(riderAssignment);
        return riderAssignment;
    }
}
//>>> Clean Arch / Inbound Adaptor
