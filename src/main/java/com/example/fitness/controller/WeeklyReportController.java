package com.example.fitness.controller;

import com.example.fitness.dto.WeeklyReportDTO;
import com.example.fitness.service.WeeklyReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class WeeklyReportController {

    @Autowired
    private WeeklyReportService weeklyReportService;

    @GetMapping("/weekly/{userId}")
    public WeeklyReportDTO getWeeklyReport(@PathVariable Long userId) {
        return weeklyReportService.generateWeeklyReport(userId);
    }
}
