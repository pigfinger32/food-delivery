package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class OrderHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<Order>> {

    @Override
    public EntityModel<Order> process(EntityModel<Order> model) {
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/updateorderstatus"
                )
                .withRel("updateorderstatus")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/cancelorder")
                .withRel("cancelorder")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "createorder")
                .withRel("reateorder")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/completeorder")
                .withRel("completeorder")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/confirmorder")
                .withRel("confirmorder")
        );

        return model;
    }
}
