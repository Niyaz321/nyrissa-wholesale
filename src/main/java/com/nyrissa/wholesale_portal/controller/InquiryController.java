package com.nyrissa.wholesale_portal.controller;

import com.nyrissa.wholesale_portal.dto.InquiryRequest;
import com.nyrissa.wholesale_portal.entity.Inquiry;
import com.nyrissa.wholesale_portal.service.InquiryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inquiries")
@CrossOrigin("*")
public class InquiryController {

    @Autowired
    private InquiryService inquiryService;

    // Customer inquiry bhejega
    @PostMapping("/send")
    public ResponseEntity<?> sendInquiry(@RequestBody InquiryRequest request) {
        try {
            Inquiry inquiry = inquiryService.sendInquiry(request);
            return ResponseEntity.ok("Inquiry sent successfully! We will contact you soon.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to send inquiry: " + e.getMessage());
        }
    }

    // Admin saari inquiries dekhega
    @GetMapping("/all")
    public ResponseEntity<List<Inquiry>> getAllInquiries() {
        return ResponseEntity.ok(inquiryService.getAllInquiries());
    }
}