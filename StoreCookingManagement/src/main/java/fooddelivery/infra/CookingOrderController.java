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
// @RequestMapping(value="/cookingOrders")
@Transactional
public class CookingOrderController {

    @Autowired
    CookingOrderRepository cookingOrderRepository;

    @RequestMapping(
        value = "/cookingOrdersreceiveorder",
        method = RequestMethod.POST,
        produces = "application/json;charset=UTF-8"
    )
    public CookingOrder receiveOrder(
        HttpServletRequest request,
        HttpServletResponse response,
        @RequestBody ReceiveOrderCommand receiveOrderCommand
    ) throws Exception {
        System.out.println("##### /cookingOrder/receiveOrder  called #####");
        CookingOrder cookingOrder = new CookingOrder();
        cookingOrder.receiveOrder(receiveOrderCommand);
        cookingOrderRepository.save(cookingOrder);
        return cookingOrder;
    }

    @RequestMapping(
        value = "/cookingOrders/{id}/acceptorder",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public CookingOrder acceptOrder(
        @PathVariable(value = "id") Long id,
        @RequestBody AcceptOrderCommand acceptOrderCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /cookingOrder/acceptOrder  called #####");
        Optional<CookingOrder> optionalCookingOrder = cookingOrderRepository.findById(
            id
        );

        optionalCookingOrder.orElseThrow(() -> new Exception("No Entity Found")
        );
        CookingOrder cookingOrder = optionalCookingOrder.get();
        cookingOrder.acceptOrder(acceptOrderCommand);

        cookingOrderRepository.save(cookingOrder);
        return cookingOrder;
    }
}
//>>> Clean Arch / Inbound Adaptor
