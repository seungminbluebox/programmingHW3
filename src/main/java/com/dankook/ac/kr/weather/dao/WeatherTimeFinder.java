package com.dankook.ac.kr.weather.dao;

import com.dankook.ac.kr.weather.dto.Weather;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class WeatherTimeFinder {

    private final WeatherDataImporter dataImporter;

    public WeatherTimeFinder(WeatherDataImporter dataImporter) {
        this.dataImporter = dataImporter;
    }

    public List<Weather> findByLocationAndTime(String location, LocalDateTime startTime, LocalDateTime endTime) {
        List<Weather> allData = dataImporter.getAllWeatherData();

        return allData.stream()
                .filter(w -> location == null || location.isEmpty() || w.getLocation().contains(location))
                .filter(w -> startTime == null || !w.getObservationTime().isBefore(startTime))
                .filter(w -> endTime == null || !w.getObservationTime().isAfter(endTime))
                .collect(Collectors.toList());
    }

    public List<Weather> findAll() {
        return dataImporter.getAllWeatherData();
    }
}
