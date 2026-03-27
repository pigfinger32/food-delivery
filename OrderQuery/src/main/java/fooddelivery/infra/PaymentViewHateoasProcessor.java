package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class PaymentViewHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<PaymentView>> {

    @Override
    public EntityModel<PaymentView> process(EntityModel<PaymentView> model) {
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/approvepaymentview"
                )
                .withRel("approvepaymentview")
        );
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/refundpaymentview"
                )
                .withRel("refundpaymentview")
        );

        return model;
    }
}
