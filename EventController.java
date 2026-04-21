package com.example.campus.controller;

import com.example.campus.entity.Event;
import com.example.campus.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EventController {

    @Autowired
    private EventRepository eventRepository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("events", eventRepository.findAll());
        return "index";
    }

    @PostMapping("/add-event")
    public String addEvent(@RequestParam String name, @RequestParam String date, @RequestParam String location) {
        eventRepository.save(new Event(name, date, location));
        return "redirect:/";
    }
}
