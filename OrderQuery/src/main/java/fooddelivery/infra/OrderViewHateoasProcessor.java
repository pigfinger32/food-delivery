package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class OrderViewHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<OrderView>> {

    @Override
    public EntityModel<OrderView> process(EntityModel<OrderView> model) {
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "registerorderview"
                )
                .withRel("egisterorderview")
        );
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/completeorderview"
                )
                .withRel("completeorderview")
        );
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() + "/cancelorderview"
                )
                .withRel("cancelorderview")
        );

        return model;
    }
}
