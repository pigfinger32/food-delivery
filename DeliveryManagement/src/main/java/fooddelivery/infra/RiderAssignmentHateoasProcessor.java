package fooddelivery.infra;

import fooddelivery.domain.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.RepresentationModelProcessor;
import org.springframework.stereotype.Component;

@Component
public class RiderAssignmentHateoasProcessor
    implements RepresentationModelProcessor<EntityModel<RiderAssignment>> {

    @Override
    public EntityModel<RiderAssignment> process(
        EntityModel<RiderAssignment> model
    ) {
        model.add(
            Link
                .of(model.getRequiredLink("self").getHref() + "assignrider")
                .withRel("ssignrider")
        );

        return model;
    }
}
