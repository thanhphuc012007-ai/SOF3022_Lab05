package vn.edu.sof3022.workshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vn.edu.sof3022.workshop.service.RegistrationService;
import vn.edu.sof3022.workshop.service.WorkshopService;

@Controller
public class HomeController {

    private final WorkshopService workshopService;
    private final RegistrationService registrationService;

    public HomeController(WorkshopService workshopService, RegistrationService registrationService) {
        this.workshopService = workshopService;
        this.registrationService = registrationService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("workshops", workshopService.findAll());
        model.addAttribute("totalWorkshops", workshopService.findAll().size());
        model.addAttribute("totalRegistrations", registrationService.findAll().size());
        model.addAttribute("totalSeats", workshopService.totalSeats());
        model.addAttribute("totalRegisteredSeats", workshopService.totalRegisteredSeats());
        return "index";
    }
}
