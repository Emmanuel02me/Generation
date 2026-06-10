package com.Lead.Generation.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.Lead.Generation.Model.Stranger;
import com.Lead.Generation.ServiceImplementation.StrangerServiceImplementation;

@Controller // not @RestController because we are returning a view (HTML page) not JSON
public class StrangerViewController {

    private final StrangerServiceImplementation strangerServiceImpl;

    public StrangerViewController(StrangerServiceImplementation strangerServiceImpl) {
        this.strangerServiceImpl = strangerServiceImpl;
    }

    // opening the registration form
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("stranger", new Stranger()); // sending an empty Stranger object to the form for data binding
        return "form"; // return to form.html from the templates
    }

    // 2. receiving form submission and saving to database
    @PostMapping("/submit-form")
    public String saveFromForm(@ModelAttribute("stranger") Stranger stranger) {
        strangerServiceImpl.createLead(stranger); // calling the service to save the Stranger object to the database
        return "redirect:/register?success"; // returning back to the form with a success message in the query parameter
    }

    @GetMapping("/users")
    public String showManageUsersPage() {
        return "manage-users"; // corresponds to manage-users.html
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/register";
    }
}
