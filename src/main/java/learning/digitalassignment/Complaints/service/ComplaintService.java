package learning.digitalassignment.Complaints.service;

import learning.digitalassignment.Complaints.model.Complaint;
import learning.digitalassignment.Complaints.repository.ComplaintRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {

    private final ComplaintRepository repository;

    public ComplaintService(ComplaintRepository repository) {
        this.repository = repository;
    }

    // Add a new complaint
    public Complaint addComplaint(Complaint complaint) {
        return repository.save(complaint);
    }

    // Optionally, add complaint by description, createdBy, role, category
    public Complaint addComplaint(String description, String createdBy, String role, String category) {
        Complaint complaint = new Complaint();
        complaint.setDescription(description);
        complaint.setCreatedBy(createdBy);
        complaint.setRole(role);
        complaint.setCategory(category);
        return repository.save(complaint);
    }

    // Get all complaints
    public List<Complaint> getAllComplaints() {
        return repository.findAll();
    }

    // Get complaints by username
    public List<Complaint> getComplaintsByUser(String username) {
        return repository.findByCreatedBy(username);
    }

    // Delete complaint by ID
    public void deleteComplaint(Long id) {
        repository.deleteById(id);
    }
}
