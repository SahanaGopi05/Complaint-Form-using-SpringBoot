package learning.digitalassignment.Complaints.controller;

import learning.digitalassignment.Complaints.model.Complaint;
import learning.digitalassignment.Complaints.model.User;
import learning.digitalassignment.Complaints.service.ComplaintService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
public class ComplaintController {

    private final ComplaintService complaintService;

    @Autowired
    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @GetMapping("/")
    public String loginForm(Model model) {
        model.addAttribute("user", new User());
        return "index"; // templates/index.html
    }

    @PostMapping("/login")
    public String doLogin(@ModelAttribute User user, HttpSession session) {
        session.setAttribute("user", user);
        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";

        model.addAttribute("user", user);
        return "dashboard"; // templates/dashboard.html
    }

    @GetMapping("/complaints/new")
public String showComplaintForm(Model model) {
    Complaint complaint = new Complaint();
    complaint.setCreatedBy("student"); // example
    complaint.setRole("student");

    model.addAttribute("complaint", complaint);

    // Add categories for the dropdown
    List<String> categories = List.of("Wifi", "Mess", "Maintenance", "Others");
    model.addAttribute("categories", categories);

    return "complaint_form";
}

    @PostMapping("/complaints")
    public String submitComplaint(@ModelAttribute Complaint complaint, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";

        complaint.setCreatedBy(user.getName());
        complaint.setRole(user.isAdmin() ? "ADMIN" : "STUDENT");

        complaintService.addComplaint(complaint);
        return "redirect:/complaints";
    }


    @GetMapping("/complaints")
    public String listComplaints(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";

        List<Complaint> complaints;
        if (user.isAdmin()) {
            complaints = complaintService.getAllComplaints(); // admin sees all
        } else {
            complaints = complaintService.getComplaintsByUser(user.getName()); // student sees own
        }

        model.addAttribute("complaints", complaints);
        model.addAttribute("user", user);

        return "complaints_list"; // templates/complaints_list.html
    }

    @PostMapping("/complaints/delete/{id}")
    public String deleteComplaint(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/";

        // Only allow delete if admin or owner
        Complaint complaint = complaintService.getAllComplaints()
                .stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (complaint != null && (user.isAdmin() || complaint.getCreatedBy().equals(user.getName()))) {
            complaintService.deleteComplaint(id);
        }

        return "redirect:/complaints";
    }
}
