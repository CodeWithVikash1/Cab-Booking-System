package com.vikas.Cab.Booking.App.service;


import com.vikas.Cab.Booking.App.model.ServiceForm;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AddServiceFormService {

    public ServiceForm addService(ServiceForm serviceForm, MultipartFile multipartFile) throws Exception;

    public List<ServiceForm> getServices();
}
