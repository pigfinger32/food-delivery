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
// @RequestMapping(value="/cookingProcesses")
@Transactional
public class CookingProcessController {

    @Autowired
    CookingProcessRepository cookingProcessRepository;

    @RequestMapping(
        value = "/cookingProcesses/{id}/startcooking",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public CookingProcess startCooking(
        @PathVariable(value = "id") Long id,
        @RequestBody StartCookingCommand startCookingCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /cookingProcess/startCooking  called #####");
        Optional<CookingProcess> optionalCookingProcess = cookingProcessRepository.findById(
            id
        );

        optionalCookingProcess.orElseThrow(() ->
            new Exception("No Entity Found")
        );
        CookingProcess cookingProcess = optionalCookingProcess.get();
        cookingProcess.startCooking(startCookingCommand);

        cookingProcessRepository.save(cookingProcess);
        return cookingProcess;
    }

    @RequestMapping(
        value = "/cookingProcesses/{id}/finishcooking",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public CookingProcess finishCooking(
        @PathVariable(value = "id") Long id,
        @RequestBody FinishCookingCommand finishCookingCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /cookingProcess/finishCooking  called #####");
        Optional<CookingProcess> optionalCookingProcess = cookingProcessRepository.findById(
            id
        );

        optionalCookingProcess.orElseThrow(() ->
            new Exception("No Entity Found")
        );
        CookingProcess cookingProcess = optionalCookingProcess.get();
        cookingProcess.finishCooking(finishCookingCommand);

        cookingProcessRepository.save(cookingProcess);
        return cookingProcess;
    }
}
//>>> Clean Arch / Inbound Adaptor
