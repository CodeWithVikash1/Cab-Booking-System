package com.vikas.Cab.Booking.App.controller;


import com.vikas.Cab.Booking.App.model.BookingForm;
import com.vikas.Cab.Booking.App.model.ContactForm;
import com.vikas.Cab.Booking.App.model.ServiceForm;
import com.vikas.Cab.Booking.App.service.AddServiceFormService;
import com.vikas.Cab.Booking.App.service.BookingFormService;
import com.vikas.Cab.Booking.App.service.ContactFormService;
import com.vikas.Cab.Booking.App.service.ContactFormServiceImpl;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class CabController {

    private ContactFormService contactFormService;
    private BookingFormService bookingFormService;
    private AddServiceFormService addServiceFormService;

    @Autowired
    public void setContactFormService(ContactFormService contactFormService){
        this.contactFormService = contactFormService;
    }

    @Autowired
    public void setBookingFormService(BookingFormService bookingFormService){
        this.bookingFormService = bookingFormService;
    }

    @Autowired
    public void setAddServiceFormService(AddServiceFormService addServiceFormService) {
        this.addServiceFormService = addServiceFormService;
    }

    @GetMapping(path = {"/","home"})
    public String  homeView(HttpServletRequest request, Model model){
        String requestURI = request.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);
        model.addAttribute("bookingForm", new BookingForm());
        return "index";
    }

    @GetMapping("about")
    public String  aboutView(HttpServletRequest request, Model model){
        String requestURI = request.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);
        return "about";
    }

    @GetMapping("cars")
    public String  carsView(HttpServletRequest request, Model model){
        String requestURI = request.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);
        return "cars";
    }

    @GetMapping("services")
    public String  servicesView(HttpServletRequest request, Model model){
        String requestURI = request.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);

        List<ServiceForm> allServices =  addServiceFormService.getServices();
        model.addAttribute("allservices",allServices);
        return "services";

    }@GetMapping("contacts")
    public String  contactsView(HttpServletRequest request, Model model){
        String requestURI = request.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);
        model.addAttribute("contactForm", new ContactForm());
        return "contacts";
    }

    @GetMapping("/login")
    public String adminLoginView(HttpServletRequest request,Model model){
        ServletContext servletContext = request.getServletContext();
       Object attribute =   servletContext.getAttribute("logout");

        if(attribute instanceof Boolean){
            model.addAttribute("logout",attribute);
            servletContext.removeAttribute("logout");
        }


        return "adminlogin";
    }

    @PostMapping("contactform")
    public String contactForm(@Valid @ModelAttribute ContactForm contactForm , BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes){

        if(bindingResult.hasErrors()){
            model.addAttribute("bindingResult",bindingResult);
            return "contacts";
        }
        contactFormService.saveContactFromService(contactForm);
        redirectAttributes.addFlashAttribute("message","Message has been sent successfully");
        return "redirect:/contacts";
    }

    @PostMapping("bookingform")
    public String bookingForm(@Valid @ModelAttribute BookingForm bookingForm , BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes){

        if(bindingResult.hasErrors()){
            model.addAttribute("bindingResult",bindingResult);
            return "index";
        }

        else if(bookingForm.getAdult()+bookingForm.getChildren()>4){
            model.addAttribute("message","Passengers can not be more than 4");
            return "index";
        }

        bookingFormService.saveBookingFormService(bookingForm);
        redirectAttributes.addFlashAttribute("success","Your cab has been booked successfully");
        return "redirect:/home";
    }
}
