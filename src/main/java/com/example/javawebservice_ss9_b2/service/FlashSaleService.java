package com.example.javawebservice_ss9_b2.service;

// Import Logger của SLF4J
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {

    // Tạo đối tượng logger cho class hiện tại
    private static final Logger logger =
            LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {

        // Ghi log khi bắt đầu xử lý
        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {

            // Giả lập logic xử lý
            if(code.equals("ERROR")) {
                throw new RuntimeException("Mã giảm giá không hợp lệ");
            }

            // Log khi xử lý thành công
            logger.info("Áp dụng mã giảm giá thành công!");

        } catch (Exception e) {

            // Ghi log lỗi kèm Exception
            logger.error(
                    "Lỗi khi áp dụng mã giảm giá: {} cho user: {}",
                    code,
                    userId,
                    e
            );
        }
    }
}