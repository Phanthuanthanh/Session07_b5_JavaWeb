package com.restaurant.b5.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalStateException(IllegalStateException ex, Model model) {
        String message = ex.getMessage() == null ? "" : ex.getMessage().toLowerCase();
        if (message.contains("exceeds maximum size")) {
            model.addAttribute("errorMessage", "File quá lớn");
        } else {
            model.addAttribute("errorMessage", "Hệ thống gặp lỗi: " + ex.getMessage());
        }
        return "error-page";
    }
}
