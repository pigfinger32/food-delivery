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
    collectionResourceRel = "orderViews",
    path = "orderViews"
)
public interface OrderViewRepository
    extends PagingAndSortingRepository<OrderView, OrderId> {
    @Query(
        value = "select orderView " +
        "from OrderView orderView " +
        "where(:customerId is null or orderView.customerId = :customerId)"
    )
    List<OrderView> orderStatusOverview(Long customerId, Pageable pageable);
}
