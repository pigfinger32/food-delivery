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
// @RequestMapping(value="/cookingViews")
@Transactional
public class CookingViewController {

    @Autowired
    CookingViewRepository cookingViewRepository;

    @RequestMapping(
        value = "/cookingViews/{id}/finishcookingview",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public CookingView finishCookingView(
        @PathVariable(value = "id") Long id,
        @RequestBody FinishCookingViewCommand finishCookingViewCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println(
            "##### /cookingView/finishCookingView  called #####"
        );
        Optional<CookingView> optionalCookingView = cookingViewRepository.findById(
            id
        );

        optionalCookingView.orElseThrow(() -> new Exception("No Entity Found"));
        CookingView cookingView = optionalCookingView.get();
        cookingView.finishCookingView(finishCookingViewCommand);

        cookingViewRepository.save(cookingView);
        return cookingView;
    }

    @RequestMapping(
        value = "/cookingViews/{id}/startcookingview",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public CookingView startCookingView(
        @PathVariable(value = "id") Long id,
        @RequestBody StartCookingViewCommand startCookingViewCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /cookingView/startCookingView  called #####");
        Optional<CookingView> optionalCookingView = cookingViewRepository.findById(
            id
        );

        optionalCookingView.orElseThrow(() -> new Exception("No Entity Found"));
        CookingView cookingView = optionalCookingView.get();
        cookingView.startCookingView(startCookingViewCommand);

        cookingViewRepository.save(cookingView);
        return cookingView;
    }

    @RequestMapping(
        value = "/cookingViews/{id}/acceptorderview",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public CookingView acceptOrderView(
        @PathVariable(value = "id") Long id,
        @RequestBody AcceptOrderViewCommand acceptOrderViewCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /cookingView/acceptOrderView  called #####");
        Optional<CookingView> optionalCookingView = cookingViewRepository.findById(
            id
        );

        optionalCookingView.orElseThrow(() -> new Exception("No Entity Found"));
        CookingView cookingView = optionalCookingView.get();
        cookingView.acceptOrderView(acceptOrderViewCommand);

        cookingViewRepository.save(cookingView);
        return cookingView;
    }
}
//>>> Clean Arch / Inbound Adaptor
