package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class CookingProcessHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<CookingProcess>> {

    @Override
    public EntityModel<CookingProcess> process(
        EntityModel<CookingProcess> model
    ) {
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/startcooking")
                .withRel("startcooking")
        );
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "/finishcooking")
                .withRel("finishcooking")
        );

        return model;
    }
}
