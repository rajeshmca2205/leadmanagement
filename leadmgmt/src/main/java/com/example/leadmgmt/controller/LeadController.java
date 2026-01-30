package com.example.leadmgmt.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.leadmgmt.model.ContactForm;
import com.example.leadmgmt.repositorty.ContactFormRepository;
import com.example.leadmgmt.repositorty.ErrorLogRepository;
import com.example.leadmgmt.service.EmailService;
import com.example.leadmgmt.service.OtpService;


@Controller
public class LeadController {

    
    
    @Autowired 
    private ContactFormRepository contactFormRepository; 
    
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private OtpService otpService;

    @Autowired
    private ErrorLogRepository errorLogRepository; 
    
    @GetMapping("/")
    public String mobileForm() {
        return "mobile_form";
    }

    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String mobileNumber, Model model) {

        otpService.generateOtp(mobileNumber);
        model.addAttribute("mobileNumber", mobileNumber);

        return "otp-form";
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(
            @RequestParam String mobileNumber,
            @RequestParam String otp,
            Model model) {

        boolean isValid = otpService.verifyOtp(mobileNumber, otp);

        if (isValid) {
            return "contact-form";
        }

        model.addAttribute("error", "Invalid or Expired OTP");
        model.addAttribute("mobileNumber", mobileNumber);
        return "otp-form";
    }
    
    @PostMapping("/submit-form")
    public String handleForm(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String category,
            @RequestParam String notes,
            Model model) {

    	ContactForm form = new ContactForm();
        form.setName(name);
        form.setEmail(email);
        form.setPhone(phone);
        form.setCategory(category);
        form.setNotes(notes);
     

        // Send Email with Accept button
        emailService.sendFormSubmissionMailWithAcceptButton(
                "rajeshsm2205@gmail.com",
                form
        );
        
        
     
        
        return "mobile_form";
    }
    
    @GetMapping("/accept-form")
    @ResponseBody
    public String acceptForm(@RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String category,
            @RequestParam String notes,
            Model model) {
    	
    	ContactForm form = new ContactForm();
        form.setName(name);
        form.setEmail(email);
        form.setPhone(phone);
        form.setCategory(category);
        form.setNotes(notes);
     // Send Email
        ContactForm savedForm = contactFormRepository.save(form);

        // Here you can update DB status as ACCEPTED
        return "Form accepted successfully!";
    }
    
 // 📋 Dashboard with filter
    @GetMapping("/dashboard")
    public String dashboard(
            @RequestParam(required = false) String status,
            Model model) {

        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);

        long leadsLastHour = contactFormRepository.countByCreatedAtAfter(oneHourAgo);
        long errorsLastHour = errorLogRepository.countByCreatedAtAfter(oneHourAgo);

        model.addAttribute("leadsLastHour", leadsLastHour);
        model.addAttribute("errorsLastHour", errorsLastHour);
        List<ContactForm> forms = null;

        if (status == null || status.isEmpty()) {
            forms = contactFormRepository.findAll();
        } else {
           forms = contactFormRepository.findByStatus(status);
        }

        model.addAttribute("forms", forms);
        model.addAttribute("selectedStatus", status);

        return "admin-dashboard";
    }

   
    
    @PostMapping("/admin/update-status")
    public String updateStatus(
            @RequestParam("id") Long id,
            @RequestParam("status") String status) {

        ContactForm form = contactFormRepository.findById(id).orElse(null);

        if (form != null) {
            form.setStatus(status);
            contactFormRepository.save(form);
        }

        // redirect back to dashboard
        return "redirect:/admin/dashboard";
    }
}
