package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class OrderStatusHistoryHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<OrderStatusHistory>> {

    @Override
    public EntityModel<OrderStatusHistory> process(
        EntityModel<OrderStatusHistory> model
    ) {
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "recordstatushistory"
                )
                .withRel("ecordstatushistory")
        );

        return model;
    }
}
