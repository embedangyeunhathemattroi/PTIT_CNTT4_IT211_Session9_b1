package com.example.javawebservice_ss9_b2;

import com.example.javawebservice_ss9_b2.service.FlashSaleService;

public class TestFlashSale {
    public static void main(String[] args) {

        FlashSaleService service = new FlashSaleService();

        // Case thành công
        service.applyDiscount("user01", "SALE50");

        // Case lỗi
        service.applyDiscount("user02", "ERROR");
    }
}
