package com.restaurant.bai1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("restaurantName", "Nhà Hàng ABC");
        model.addAttribute("welcomeMessage", "Chào mừng bạn đến với hệ thống quản lý nhà hàng");
        return "home";
    }
}