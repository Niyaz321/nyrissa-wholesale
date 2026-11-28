package com.nyrissa.wholesale_portal.service;

import com.nyrissa.wholesale_portal.dto.InquiryRequest;
import com.nyrissa.wholesale_portal.entity.Inquiry;
import com.nyrissa.wholesale_portal.entity.Product;
import com.nyrissa.wholesale_portal.entity.User;
import com.nyrissa.wholesale_portal.repository.InquiryRepository;
import com.nyrissa.wholesale_portal.repository.ProductRepository;
import com.nyrissa.wholesale_portal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InquiryService {

    @Autowired
    private InquiryRepository inquiryRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private JavaMailSender mailSender;


    @Value("${admin.email}")
    private String adminEmail;

    public Inquiry sendInquiry(InquiryRequest request) {
        // 1. Database se User aur Product nikalo
        User customer = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Customer not found!"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found!"));


        Inquiry inquiry = new Inquiry();
        inquiry.setUser(customer);
        inquiry.setProduct(product);
        inquiry.setMessage(request.getMessage());
        Inquiry savedInquiry = inquiryRepository.save(inquiry);

        // 3. Admin ko Email bhejo
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(adminEmail);
        mail.setSubject("New Wholesale Inquiry: " + product.getName());
        mail.setText(
                "Hello Admin,\n\n" +
                        "You have received a new product inquiry on Nyrissa Portal:\n\n" +
                        "Product Name: " + product.getName() + " (" + product.getCategory() + ")\n" +
                        "Customer Name: " + customer.getName() + "\n" +
                        "Customer Phone: " + customer.getPhone() + "\n" +
                        "Customer Email: " + customer.getEmail() + "\n" +
                        "Message: " + (request.getMessage() != null ? request.getMessage() : "Please share wholesale details.") + "\n\n" +
                        "Please contact the buyer directly."
        );

        mailSender.send(mail);

        return savedInquiry;
    }


    public List<Inquiry> getAllInquiries() {
        return inquiryRepository.findAll();
    }
}