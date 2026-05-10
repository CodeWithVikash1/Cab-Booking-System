package com.vikas.Cab.Booking.App.controller;

import com.vikas.Cab.Booking.App.model.BookingForm;
import com.vikas.Cab.Booking.App.model.ContactForm;
import com.vikas.Cab.Booking.App.model.ServiceForm;
import com.vikas.Cab.Booking.App.service.AddServiceFormService;
import com.vikas.Cab.Booking.App.service.AdminCredentialService;
import com.vikas.Cab.Booking.App.service.BookingFormService;
import com.vikas.Cab.Booking.App.service.ContactFormService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.cdi.Eager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("admin")
public class AdminController {

    private ContactFormService contactFormService;
    private AdminCredentialService adminCredentialService;
    private BookingFormService bookingFormService;
    private AddServiceFormService addServiceFormService;

    @Autowired
    public void setContactFormService(ContactFormService contactFormService) {
        this.contactFormService = contactFormService;
    }

    @Autowired
    public void setAdminCredentialService(AdminCredentialService adminCredentialService) {
        this.adminCredentialService = adminCredentialService;
    }

    @Autowired
    public void setBookingFormService(BookingFormService bookingFormService) {
        this.bookingFormService = bookingFormService;
    }

    @Autowired
    public void setAddServiceFormService(AddServiceFormService addServiceFormService) {
        this.addServiceFormService = addServiceFormService;
    }

    @GetMapping("/dashboard")
    public String adminDashboard(){
        return "admin/dashboard";
    }

    @GetMapping("/showAllContacts")
    public String showAllContacts(Model model){
        List<ContactForm> contactForms = contactFormService.showAllContacts();
        model.addAttribute("contactForms",contactForms);
        return "admin/showallcontacts";
    }

    @GetMapping("/deleteContact/{id}")
    public String deleteContact(@PathVariable int id, RedirectAttributes redirectAttributes){
        contactFormService.deleteContact(id);
        redirectAttributes.addFlashAttribute("message","Contact has been deleted successfully");
        return "redirect:/admin/showAllContacts";
    }

    @GetMapping("/changeCredentials")
    public String showForm() {
        return "admin/changeCredentials";
    }

    @PostMapping("/changeCredentials")
    public String changeCredentialView(@RequestParam("oldusername") String oldusername,
                                       @RequestParam("oldpassword") String oldpassword,
                                       @RequestParam("newusername") String newusername,
                                       @RequestParam("newpassword") String newpassword,
                                       RedirectAttributes redirectAttributes){

        String result = adminCredentialService.checkAdminCredentials(oldusername,oldpassword);
        System.out.println(result);
        if(result.equals("success")){
            result = adminCredentialService.updateAdminCredentials(oldusername, newusername, newpassword);

            redirectAttributes.addFlashAttribute("message",result);
        }
        else{
            redirectAttributes.addFlashAttribute("message",result);
        }
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/showAllBookings")
    public String showAllBookings(Model model){
        List<BookingForm> bookingForms = bookingFormService.showAllBookings();
        model.addAttribute("bookingForms",bookingForms);
        return "admin/showallbookings";
    }

    @GetMapping("/deleteBooking/{id}")
    public String deleteBooking(@PathVariable int id, RedirectAttributes redirectAttributes){
        bookingFormService.deleteBookingById(id);
        redirectAttributes.addFlashAttribute("message","Booking has been deleted successfully");
        return "redirect:/admin/showAllBookings";
    }

    @GetMapping("addService")
    public String addServiceView(){
        return "admin/addservice";
    }

    @InitBinder
    public void stopBinding(WebDataBinder webDataBinder){
        webDataBinder.setDisallowedFields("image");
    }

    @PostMapping("addService")
    public String addService(@ModelAttribute ServiceForm serviceForm, @RequestParam("image") MultipartFile multipartFile,RedirectAttributes redirectAttributes){
        String filename = multipartFile.getOriginalFilename();
        serviceForm.setImage(filename);
        try {
            ServiceForm serviceForm1 = addServiceFormService.addService(serviceForm, multipartFile);

            if(serviceForm1 != null){
                redirectAttributes.addFlashAttribute("message","Service has been added successfully");
            }
            else {
                redirectAttributes.addFlashAttribute("message","Something went wrong");

            }
        }
        catch(Exception e){
            redirectAttributes.addFlashAttribute("message","Something went wrong");
        }
        return "redirect:/admin/addService";
    }
}
