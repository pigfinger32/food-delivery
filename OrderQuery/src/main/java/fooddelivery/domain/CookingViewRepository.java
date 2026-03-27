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
    collectionResourceRel = "cookingViews",
    path = "cookingViews"
)
public interface CookingViewRepository
    extends PagingAndSortingRepository<CookingView, Long> {
    @Query(
        value = "select cookingView " +
        "from CookingView cookingView " +
        "where(:orderId is null or cookingView.orderId = :orderId)"
    )
    CookingView cookingProgressDetail(Long orderId);
}
