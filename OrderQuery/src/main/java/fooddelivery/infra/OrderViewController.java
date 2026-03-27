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
// @RequestMapping(value="/orderViews")
@Transactional
public class OrderViewController {

    @Autowired
    OrderViewRepository orderViewRepository;

    @RequestMapping(
        value = "/orderViewsregisterorderview",
        method = RequestMethod.POST,
        produces = "application/json;charset=UTF-8"
    )
    public OrderView registerOrderView(
        HttpServletRequest request,
        HttpServletResponse response,
        @RequestBody RegisterOrderViewCommand registerOrderViewCommand
    ) throws Exception {
        System.out.println("##### /orderView/registerOrderView  called #####");
        OrderView orderView = new OrderView();
        orderView.registerOrderView(registerOrderViewCommand);
        orderViewRepository.save(orderView);
        return orderView;
    }

    @RequestMapping(
        value = "/orderViews/{id}/completeorderview",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public OrderView completeOrderView(
        @PathVariable(value = "id") OrderId id,
        @RequestBody CompleteOrderViewCommand completeOrderViewCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /orderView/completeOrderView  called #####");
        Optional<OrderView> optionalOrderView = orderViewRepository.findById(
            id
        );

        optionalOrderView.orElseThrow(() -> new Exception("No Entity Found"));
        OrderView orderView = optionalOrderView.get();
        orderView.completeOrderView(completeOrderViewCommand);

        orderViewRepository.save(orderView);
        return orderView;
    }

    @RequestMapping(
        value = "/orderViews/{id}/cancelorderview",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public OrderView cancelOrderView(
        @PathVariable(value = "id") OrderId id,
        @RequestBody CancelOrderViewCommand cancelOrderViewCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println("##### /orderView/cancelOrderView  called #####");
        Optional<OrderView> optionalOrderView = orderViewRepository.findById(
            id
        );

        optionalOrderView.orElseThrow(() -> new Exception("No Entity Found"));
        OrderView orderView = optionalOrderView.get();
        orderView.cancelOrderView(cancelOrderViewCommand);

        orderViewRepository.save(orderView);
        return orderView;
    }
}
//>>> Clean Arch / Inbound Adaptor
