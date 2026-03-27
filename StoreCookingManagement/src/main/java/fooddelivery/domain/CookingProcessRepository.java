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
    collectionResourceRel = "cookingProcesses",
    path = "cookingProcesses"
)
public interface CookingProcessRepository
    extends PagingAndSortingRepository<CookingProcess, Long> {
    @Query(
        value = "select cookingProcess " +
        "from CookingProcess cookingProcess " +
        "where(:storeOwnerId is null or cookingProcess.storeOwnerId = :storeOwnerId)"
    )
    List<CookingProcess> cookingProcessDashboard(
        Long storeOwnerId,
        Pageable pageable
    );
}
