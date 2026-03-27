package fooddelivery.domain;

import fooddelivery.domain.*;
import fooddelivery.infra.AbstractEvent;
import java.util.*;
import lombok.*;

@Data
@ToString
public class CookFinished extends AbstractEvent {

    private Long cookingProcessId;
    private Date finishedAt;
    private Object processStatus;
    private Boolean deliveryCalled;
}
