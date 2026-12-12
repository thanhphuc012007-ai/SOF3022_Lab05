package vn.edu.sof3022.workshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vn.edu.sof3022.workshop.config.BeanIdentity;

@Controller
public class ScopeController {

    private final BeanIdentity singletonIdentity;
    private final BeanIdentity requestIdentity;
    private final BeanIdentity sessionIdentity;

    @Autowired
    public ScopeController(@Qualifier("singletonIdentity") BeanIdentity singletonIdentity,
                           @Qualifier("requestIdentity") BeanIdentity requestIdentity,
                           @Qualifier("sessionIdentity") BeanIdentity sessionIdentity) {
        this.singletonIdentity = singletonIdentity;
        this.requestIdentity = requestIdentity;
        this.sessionIdentity = sessionIdentity;
    }

    @GetMapping("/scope")
    public String scope(Model model) {
        singletonIdentity.increaseViewCount();
        requestIdentity.increaseViewCount();
        sessionIdentity.increaseViewCount();

        model.addAttribute("singleton", singletonIdentity);
        model.addAttribute("request", requestIdentity);
        model.addAttribute("session", sessionIdentity);
        return "scope";
    }
}
