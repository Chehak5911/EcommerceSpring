package com.example.EcommerceSpring.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//When we make a call to /api/categories
@RequestMapping("/api/categories")
public class CategoryController {

    @GetMapping
    public String getCategory(){
        return "Cosmetics";
    }

    @PostMapping()
    public String postCategory(){
        return "Posted";
    }

    //We make a call to .api/categories/count
    @GetMapping("/count")
    public int getCount(){
        return 5;
    }
}
