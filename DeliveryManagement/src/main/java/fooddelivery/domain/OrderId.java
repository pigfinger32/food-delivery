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
public class OrderId {

    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long orderId;

    @GeneratedValue(strategy = GenerationType.AUTO)
    private Date createdAt;
}
//>>> DDD / Value Object
