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
    collectionResourceRel = "riderAssignments",
    path = "riderAssignments"
)
public interface RiderAssignmentRepository
    extends PagingAndSortingRepository<RiderAssignment, Long> {
    @Query(
        value = "select riderAssignment " +
        "from RiderAssignment riderAssignment " +
        "where(:riderId is null or riderAssignment.riderId = :riderId)"
    )
    List<RiderAssignment> riderAssignmentList(Long riderId, Pageable pageable);
}
