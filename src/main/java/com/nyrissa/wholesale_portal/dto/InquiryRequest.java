package com.nyrissa.wholesale_portal.dto;

import lombok.Data;

@Data
public class InquiryRequest {

    private Long userId;
    private Long productId;
    private String message;
}
