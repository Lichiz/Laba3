package org.example.controllers;

import org.example.repositories.MissionRepository;
import org.example.models.MissionEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class WebController {

    @Autowired
    private MissionRepository repository;

    @GetMapping("/")
    public String showIndex() {
        return "index";
    }

    @GetMapping("/archive")
    public String showArchive(Model model) {
        model.addAttribute("missions", repository.findAll());
        return "archive";
    }

    @GetMapping("/mission/{id}")
    public String showReport(@PathVariable Long id, Model model) {
        MissionEntity mission = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Миссия не найдена"));
        model.addAttribute("mission", mission);
        return "report";
    }
}