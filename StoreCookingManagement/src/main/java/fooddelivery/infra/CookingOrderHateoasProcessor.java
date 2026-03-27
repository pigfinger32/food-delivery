package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class CookingOrderHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<CookingOrder>> {

    @Override
    public EntityModel<CookingOrder> process(EntityModel<CookingOrder> model) {
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "receiveorder")
                .withRel("eceiveorder")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/acceptorder")
                .withRel("acceptorder")
        );

        return model;
    }
}
