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
    collectionResourceRel = "paymentViews",
    path = "paymentViews"
)
public interface PaymentViewRepository
    extends PagingAndSortingRepository<PaymentView, Long> {
    @Query(
        value = "select paymentView " +
        "from PaymentView paymentView " +
        "where(:paymentId is null or paymentView.paymentId = :paymentId)"
    )
    PaymentView paymentStatusSummary(Long paymentId);
}
