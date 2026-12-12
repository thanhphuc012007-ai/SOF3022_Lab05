package vn.edu.sof3022.workshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.edu.sof3022.workshop.model.NotificationType;
import vn.edu.sof3022.workshop.model.Workshop;
import vn.edu.sof3022.workshop.service.NotificationDispatcher;
import vn.edu.sof3022.workshop.service.NotificationSettings;
import vn.edu.sof3022.workshop.service.WorkshopService;

@Controller
@RequestMapping("/settings/notifications")
public class NotificationSettingController {

    private final NotificationSettings notificationSettings;
    private final NotificationDispatcher notificationDispatcher;
    private final WorkshopService workshopService;

    public NotificationSettingController(NotificationSettings notificationSettings,
                                         NotificationDispatcher notificationDispatcher,
                                         WorkshopService workshopService) {
        this.notificationSettings = notificationSettings;
        this.notificationDispatcher = notificationDispatcher;
        this.workshopService = workshopService;
    }

    @GetMapping
    public String show(Model model) {
        NotificationType currentType = notificationSettings.getCurrentType();
        model.addAttribute("selectedType", currentType);
        if (!model.containsAttribute("preview")) {
            model.addAttribute("preview", notificationDispatcher.preview(currentType, sampleWorkshop()));
            model.addAttribute("previewType", currentType);
        }
        return "notification-settings";
    }

    @PostMapping
    public String update(@RequestParam("notificationType") NotificationType notificationType,
                         RedirectAttributes redirectAttributes) {
        notificationSettings.setCurrentType(notificationType);
        redirectAttributes.addFlashAttribute("preview",
                notificationDispatcher.preview(notificationType, sampleWorkshop()));
        redirectAttributes.addFlashAttribute("previewType", notificationType);
        redirectAttributes.addFlashAttribute("settingSaved", true);
        return "redirect:/settings/notifications";
    }

    private Workshop sampleWorkshop() {
        return workshopService.findAll().get(0);
    }
}
