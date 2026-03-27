package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class CookingViewHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<CookingView>> {

    @Override
    public EntityModel<CookingView> process(EntityModel<CookingView> model) {
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/finishcookingview"
                )
                .withRel("finishcookingview")
        );
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() +
                    "/startcookingview"
                )
                .withRel("startcookingview")
        );
        model.add(
            Link
                .of(
                    model.getRequiredLink("self").getHref() + "/acceptorderview"
                )
                .withRel("acceptorderview")
        );

        return model;
    }
}
