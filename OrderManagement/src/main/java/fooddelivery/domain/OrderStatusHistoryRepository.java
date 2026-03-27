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
    collectionResourceRel = "orderStatusHistories",
    path = "orderStatusHistories"
)
public interface OrderStatusHistoryRepository
    extends PagingAndSortingRepository<OrderStatusHistory, Long> {
    @Query(
        value = "select orderStatusHistory " +
        "from OrderStatusHistory orderStatusHistory " +
        "where(:orderId is null or orderStatusHistory.orderId = :orderId)"
    )
    List<OrderStatusHistory> statusHistoryLog(Long orderId, Pageable pageable);
}
