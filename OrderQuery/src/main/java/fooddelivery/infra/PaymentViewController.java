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
// @RequestMapping(value="/paymentViews")
@Transactional
public class PaymentViewController {

    @Autowired
    PaymentViewRepository paymentViewRepository;

    @RequestMapping(
        value = "/paymentViews/{id}/approvepaymentview",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public PaymentView approvePaymentView(
        @PathVariable(value = "id") Long id,
        @RequestBody ApprovePaymentViewCommand approvePaymentViewCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println(
            "##### /paymentView/approvePaymentView  called #####"
        );
        Optional<PaymentView> optionalPaymentView = paymentViewRepository.findById(
            id
        );

        optionalPaymentView.orElseThrow(() -> new Exception("No Entity Found"));
        PaymentView paymentView = optionalPaymentView.get();
        paymentView.approvePaymentView(approvePaymentViewCommand);

        paymentViewRepository.save(paymentView);
        return paymentView;
    }

    @RequestMapping(
        value = "/paymentViews/{id}/refundpaymentview",
        method = RequestMethod.PUT,
        produces = "application/json;charset=UTF-8"
    )
    public PaymentView refundPaymentView(
        @PathVariable(value = "id") Long id,
        @RequestBody RefundPaymentViewCommand refundPaymentViewCommand,
        HttpServletRequest request,
        HttpServletResponse response
    ) throws Exception {
        System.out.println(
            "##### /paymentView/refundPaymentView  called #####"
        );
        Optional<PaymentView> optionalPaymentView = paymentViewRepository.findById(
            id
        );

        optionalPaymentView.orElseThrow(() -> new Exception("No Entity Found"));
        PaymentView paymentView = optionalPaymentView.get();
        paymentView.refundPaymentView(refundPaymentViewCommand);

        paymentViewRepository.save(paymentView);
        return paymentView;
    }
}
//>>> Clean Arch / Inbound Adaptor
