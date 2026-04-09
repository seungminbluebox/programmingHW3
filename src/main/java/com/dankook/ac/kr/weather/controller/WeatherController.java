package com.dankook.ac.kr.weather.controller;

import com.dankook.ac.kr.weather.dao.WeatherTimeFinder;
import com.dankook.ac.kr.weather.dto.Weather;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class WeatherController {

    private final WeatherTimeFinder weatherTimeFinder;

    public WeatherController(WeatherTimeFinder weatherTimeFinder) {
        this.weatherTimeFinder = weatherTimeFinder;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/weather";
    }

    @GetMapping("/weather")
    public String weatherSearch(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime,
            Model model) {

        List<Weather> results;
        if (location == null && startTime == null && endTime == null) {
            results = weatherTimeFinder.findAll();
        } else {
            results = weatherTimeFinder.findByLocationAndTime(location, startTime, endTime);
        }

        model.addAttribute("results", results);
        model.addAttribute("location", location);
        model.addAttribute("startTime", startTime);
        model.addAttribute("endTime", endTime);
        return "weather";
    }
}
