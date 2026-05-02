package org.example.controllers;
import org.example.repositories.MissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @Autowired
    private MissionRepository repository;

    @GetMapping("/archive")
    public String showArchive(Model model) {
        model.addAttribute("missions", repository.findAll());
        return "index";
    }
}