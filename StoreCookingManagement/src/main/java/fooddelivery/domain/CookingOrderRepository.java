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
    collectionResourceRel = "cookingOrders",
    path = "cookingOrders"
)
public interface CookingOrderRepository
    extends PagingAndSortingRepository<CookingOrder, Long> {
    @Query(
        value = "select cookingOrder " +
        "from CookingOrder cookingOrder " +
        "where(:storeId is null or cookingOrder.storeId = :storeId)"
    )
    List<CookingOrder> cookingOrderList(Long storeId, Pageable pageable);

    @Query(
        value = "select cookingOrder " +
        "from CookingOrder cookingOrder " +
        "where(:cookingOrderId is null or cookingOrder.cookingOrderId = :cookingOrderId)"
    )
    CookingOrder cookingOrderDetail(Long cookingOrderId);
}
