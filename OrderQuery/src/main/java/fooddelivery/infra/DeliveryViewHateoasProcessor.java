package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class DeliveryViewHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<DeliveryView>> {

    @Override
    public EntityModel<DeliveryView> process(EntityModel<DeliveryView> model) {
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/completedeliveryview"
                )
                .withRel("completedeliveryview")
        );
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/startdeliveryview"
                )
                .withRel("startdeliveryview")
        );

        return model;
    }
}
