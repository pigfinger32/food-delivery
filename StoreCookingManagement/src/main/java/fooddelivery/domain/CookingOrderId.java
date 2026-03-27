package fooddelivery.domain;

import java.util.Date;
import java.util.List;
import javax.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

//<<< DDD / Value Object
@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CookingOrderId {

    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long cookingOrderId;

    @GeneratedValue(strategy = GenerationType.AUTO)
    private Date createdAt;
}
//>>> DDD / Value Object
