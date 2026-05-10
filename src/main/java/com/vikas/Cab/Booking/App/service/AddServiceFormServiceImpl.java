package com.vikas.Cab.Booking.App.service;

import com.vikas.Cab.Booking.App.model.ServiceForm;
import com.vikas.Cab.Booking.App.repository.AddServiceFormRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class AddServiceFormServiceImpl implements AddServiceFormService{

    private AddServiceFormRepo addServiceFormRepo;

    @Autowired
    public void setAddServiceFormRepo(AddServiceFormRepo addServiceFormRepo) {
        this.addServiceFormRepo = addServiceFormRepo;
    }

    @Transactional(rollbackOn = Exception.class)
    @Override
    public ServiceForm addService(ServiceForm serviceForm, MultipartFile multipartFile) throws Exception {
        ServiceForm save = null;
        try {
            save = addServiceFormRepo.save(serviceForm);

            if(save!=null) {
                String path = "C:\\Users\\gargv\\Documents\\CodeAdda\\Spring Boot\\Cab-Booking-App\\src\\main\\resources\\static\\myserviceimg\\" + multipartFile.getOriginalFilename();
                byte[] bytes = multipartFile.getBytes();

                FileOutputStream fileOutputStream = new FileOutputStream(path);
                fileOutputStream.write(bytes);
            }
        } catch (Exception e) {
            save=null;
            throw e;

        }
        return save;
    }

    @Override
    public List<ServiceForm> getServices() {
        return addServiceFormRepo.findAll();
    }
}
