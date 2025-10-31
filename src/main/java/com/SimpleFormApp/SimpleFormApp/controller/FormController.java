package com.SimpleFormApp.SimpleFormApp.controller;
import com.SimpleFormApp.SimpleFormApp.entity.UserMessage;
import com.SimpleFormApp.SimpleFormApp.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class FormController {

    @Autowired
    private MessageRepository repo;

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("userMessage", new UserMessage());
        return "form";
    }

    @PostMapping("/submit")
    public String submitForm(@ModelAttribute UserMessage userMessage, Model model) {
        repo.save(userMessage);
        model.addAttribute("message", "Data Saved Successfully!");
        return "form";
    }
}
