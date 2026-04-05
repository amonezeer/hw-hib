package org.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/contacts")
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("contacts", service.findAll());
        model.addAttribute("contact", new Contact());
        return "contacts";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Contact contact) {
        service.save(contact);
        return "redirect:/contacts";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        service.findById(id).ifPresent(c -> model.addAttribute("editContact", c));
        model.addAttribute("contacts", service.findAll());
        model.addAttribute("contact", new Contact());
        return "contacts";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Contact contact) {
        contact.setId(id);
        service.save(contact);
        return "redirect:/contacts";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/contacts";
    }
}
