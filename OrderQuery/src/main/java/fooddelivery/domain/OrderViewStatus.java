package fooddelivery.domain;

import java.util.Date;
import java.util.List;
import javax.persistence.*;
import lombok.Data;
import org.springframework.beans.BeanUtils;

public enum OrderViewStatus {
    PLACED,
    CANCELLED,
    PAYMENT_APPROVED,
    PAYMENT_REFUNDED,
    ACCEPTED,
    COOKING,
    COOK_FINISHED,
    DELIVERING,
    COMPLETED,
}
