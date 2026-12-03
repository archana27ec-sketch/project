package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AttendanceController {

    @GetMapping("/attendance")
    public String attendancePage() {
        return "attendance";
    }

    @PostMapping("/markAttendance")
    public String markAttendance(
        @RequestParam String name, Model model) {

        if (name != null && !name.trim().isEmpty()) {
            model.addAttribute("message",
                name + " is Present");
        } else {
            model.addAttribute("message",
                "Please enter student name");
        }

        return "attendance";
    }
}