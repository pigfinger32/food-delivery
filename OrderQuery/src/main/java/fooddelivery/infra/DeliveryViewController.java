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
// @RequestMapping(value="/deliveryViews")
@Transactional
public class DeliveryViewController {

    @Autowired
    DeliveryViewRepository deliveryViewRepository;

    @RequestMapping(
        value = "/deliveryViews/{id}/completedeliveryview",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public DeliveryView completeDeliveryView(
        @PathVariable(value = "id") Long id,
        @RequestBody CompleteDeliveryViewCommand completeDeliveryViewCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println(
            "##### /deliveryView/completeDeliveryView  called #####"
        );
        Optional<DeliveryView> optionalDeliveryView = deliveryViewRepository.findById(
            id
        );

        optionalDeliveryView.orElseThrow(() -> new Exception("No Entity Found")
        );
        DeliveryView deliveryView = optionalDeliveryView.get();
        deliveryView.completeDeliveryView(completeDeliveryViewCommand);

        deliveryViewRepository.save(deliveryView);
        return deliveryView;
    }

    @RequestMapping(
        value = "/deliveryViews/{id}/startdeliveryview",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public DeliveryView startDeliveryView(
        @PathVariable(value = "id") Long id,
        @RequestBody StartDeliveryViewCommand startDeliveryViewCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println(
            "##### /deliveryView/startDeliveryView  called #####"
        );
        Optional<DeliveryView> optionalDeliveryView = deliveryViewRepository.findById(
            id
        );

        optionalDeliveryView.orElseThrow(() -> new Exception("No Entity Found")
        );
        DeliveryView deliveryView = optionalDeliveryView.get();
        deliveryView.startDeliveryView(startDeliveryViewCommand);

        deliveryViewRepository.save(deliveryView);
        return deliveryView;
    }
}
//>>> Clean Arch / Inbound Adaptor
