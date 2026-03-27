package fooddelivery.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.Data;

@Data
public class AssignRiderCommand {

    private Long deliveryId;
    private Long riderId;
}
