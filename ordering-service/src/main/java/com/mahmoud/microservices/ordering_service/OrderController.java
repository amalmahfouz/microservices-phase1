package com.mahmoud.microservices.ordering_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class OrderController {

    @GetMapping("/create-order")
    public String createOrder() {
        String iamUrl = "http://localhost:5001/validate";
        
        RestTemplate restTemplate = new RestTemplate();
        
        // إرسال الطلب واستقبال الرد من الخدمة الأخرى
        String responseFromIAM = restTemplate.getForObject(iamUrl, String.class);
        
        return "Order Status: Pending. (Response from IAM: " + responseFromIAM + ")";
    }
}