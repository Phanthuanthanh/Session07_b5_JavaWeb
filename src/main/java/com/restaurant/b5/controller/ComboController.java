package com.restaurant.b5.controller;

import com.restaurant.b5.model.Combo;
import com.restaurant.b5.service.ComboService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/combo")
public class ComboController {

    private static final List<String> MENU_ITEMS = List.of(
            "Gà rán", "Burger bò", "Pizza", "Khoai tây chiên", "Nước ngọt", "Salad"
    );

    private final ComboService comboService;

    public ComboController(ComboService comboService) {
        this.comboService = comboService;
    }

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("menuItems", MENU_ITEMS);
        model.addAttribute("comboList", comboService.findAll());
        return "combo-form";
    }

    @PostMapping
    public String createCombo(@RequestParam("name") String name,
                              @RequestParam(value = "itemList", required = false) List<String> itemList,
                              @RequestParam(value = "banner", required = false) MultipartFile banner,
                              Model model) {
        if (itemList == null || itemList.size() < 2) {
            model.addAttribute("error", "Combo phải có ít nhất 2 món.");
            model.addAttribute("menuItems", MENU_ITEMS);
            model.addAttribute("comboList", comboService.findAll());
            return "combo-form";
        }

        String bannerFileName = banner != null ? banner.getOriginalFilename() : null;
        Combo combo = new Combo(name, itemList, bannerFileName);
        comboService.addCombo(combo);

        System.out.println(toJson(combo));

        model.addAttribute("success", "Tạo Siêu Combo thành công");
        model.addAttribute("menuItems", MENU_ITEMS);
        model.addAttribute("comboList", comboService.findAll());
        return "combo-form";
    }

    private String toJson(Combo combo) {
        String safeName = escape(combo.getName());
        String safeBanner = escape(combo.getBannerFileName());
        String items = combo.getItemList().stream()
                .map(this::escape)
                .map(v -> "\"" + v + "\"")
                .reduce((a, b) -> a + "," + b)
                .orElse("");

        return "{"
                + "\"name\":\"" + safeName + "\"," 
                + "\"itemList\":[" + items + "],"
                + "\"bannerFileName\":" + (safeBanner == null ? "null" : "\"" + safeBanner + "\"")
                + "}";
    }

    private String escape(String value) {
        if (value == null) {
            return null;
        }
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
