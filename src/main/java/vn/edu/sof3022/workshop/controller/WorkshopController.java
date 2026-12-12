package vn.edu.sof3022.workshop.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.edu.sof3022.workshop.dto.RegistrationForm;
import vn.edu.sof3022.workshop.dto.RegistrationResult;
import vn.edu.sof3022.workshop.service.RegistrationService;
import vn.edu.sof3022.workshop.service.WorkshopService;

@Controller
@RequestMapping("/workshops")
public class WorkshopController {

    private final WorkshopService workshopService;
    private final RegistrationService registrationService;

    public WorkshopController(WorkshopService workshopService, RegistrationService registrationService) {
        this.workshopService = workshopService;
        this.registrationService = registrationService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("workshops", workshopService.findAll());
        return "workshops";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable long id, Model model) {
        model.addAttribute("workshop", workshopService.getById(id));
        if (!model.containsAttribute("registrationForm")) {
            model.addAttribute("registrationForm", new RegistrationForm());
        }
        return "workshop-detail";
    }

    @PostMapping("/{id}/register")
    public String register(@PathVariable long id,
                           @Valid @ModelAttribute("registrationForm") RegistrationForm registrationForm,
                           BindingResult bindingResult,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("workshop", workshopService.getById(id));
            return "workshop-detail";
        }

        RegistrationResult result = registrationService.register(id, registrationForm);
        if (!result.success()) {
            redirectAttributes.addFlashAttribute("errorMessage", result.message());
            return "redirect:/workshops/" + id;
        }

        redirectAttributes.addFlashAttribute("registrationResult", result);
        return "redirect:/registrations";
    }
}
