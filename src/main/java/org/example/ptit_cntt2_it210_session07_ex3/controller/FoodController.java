package org.example.ptit_cntt2_it210_session07_ex3.controller;

import org.example.ptit_cntt2_it210_session07_ex3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/bai3")
public class FoodController {
    private static List<Food> foodList = new ArrayList<>();

    @GetMapping("/add-food")
    public String foodForm(Model model){
        model.addAttribute("food", new Food());
        model.addAttribute("categories", Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng"));
        return "food-form";
    }

    @PostMapping("/add-food")
    public String handleAddFood(@ModelAttribute("food") Food food, @RequestParam("image") MultipartFile file, Model model){
        if(file.isEmpty()){
            model.addAttribute("error", "Vui lòng đính kèm ảnh!");
            return "food-form";
        }

        String fileName = file.getOriginalFilename();
        if (fileName != null && !fileName.toLowerCase().matches(".*\\.(jpg|png|jpeg)$")) {
            model.addAttribute("error", "Chỉ chấp nhận file .jpg, .png, .jpeg!");
            return "food-form";
        }

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá tiền phải >= 0!");
            return "food-form";
        }

        try {
            File uploadDir = new File("C:/RikkeiFood_Temp/");
            if (!uploadDir.exists()){
                uploadDir.mkdirs();
            }

            File destination = new File(uploadDir.getAbsolutePath() + "/" + fileName);
            file.transferTo(destination);

            food.setImageUrl(fileName);
            foodList.add(food);

            System.out.println("--- Thêm món ăn thành công ---");
            System.out.println("Tên món: " + food.getName());
            System.out.println("Giá: " + food.getPrice());
            System.out.println("Tổng số món hiện có: " + foodList.size());

        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Lỗi khi lưu file!");
            return "food-form";
        }
        return "success";
    }
}
