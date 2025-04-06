package com.pbl.sehrersterprototyp.controllers;

import com.pbl.sehrersterprototyp.models.AppUser;
import com.pbl.sehrersterprototyp.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AppController {

    private final UserService userService;

    public AppController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/")
    public String index() {
        return "login";
    }

    @GetMapping("/signup")
    public String showSignupPage(Model model) {
        model.addAttribute("user", new AppUser());
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@ModelAttribute AppUser user, Model model) {
        String message = userService.register(user);
        if (message.equals("User registered successfully")) {
            return "redirect:/login";
        } else {
            model.addAttribute("errorMessage", message);
            return "sign";
        }
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/admindashboard")
    public String showAdminDashboardPage(){
        return "admindashboard";
    }

    @GetMapping("/adminattendance")
    public String showAdminAttendancePage(){
        return "adminattendance";
    }

    @GetMapping("/adminresults")
    public String showAdminResultsPage(){
        return "adminresults";
    }

    @GetMapping("/managestudents")
    public String showManageStudentsPage(){
        return "managestudents";
    }

    @GetMapping("/studentdashboard")
    public String showStudentDashboardPage(){
        return "studentdashboard";
    }

    @GetMapping("/studentattendance")
    public String showStudentAttendancePage(){
        return "studentattendance";
    }

    @GetMapping("/studentnotice")
    public String showStudentNoticePage(){
        return "studentnotice";
    }

    @GetMapping("/studentpayment")
    public String showStudentPaymentPage(){
        return "studentpayment";
    }

    @GetMapping("/studentresults")
    public String showStudentResultsPage(){
        return "studentresults";
    }

}