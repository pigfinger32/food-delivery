package fooddelivery.domain;

import fooddelivery.domain.*;
import java.util.Date;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

//<<< PoEAA / Repository
@RepositoryRestResource(
    collectionResourceRel = "deliveryViews",
    path = "deliveryViews"
)
public interface DeliveryViewRepository
    extends PagingAndSortingRepository<DeliveryView, Long> {
    @Query(
        value = "select deliveryView " +
        "from DeliveryView deliveryView " +
        "where(:orderId is null or deliveryView.orderId = :orderId)"
    )
    DeliveryView deliveryStatusDetail(Long orderId);
}
