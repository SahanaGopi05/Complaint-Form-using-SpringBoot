package learning.digitalassignment.Complaints.repository;

import learning.digitalassignment.Complaints.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByCreatedBy(String createdBy);
}
