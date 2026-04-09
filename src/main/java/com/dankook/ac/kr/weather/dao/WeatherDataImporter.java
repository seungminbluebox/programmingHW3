package com.dankook.ac.kr.weather.dao;

import com.dankook.ac.kr.weather.dto.Weather;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

@Component
public class WeatherDataImporter {

    private final WeatherParser weatherParser;
    private final List<Weather> weatherDataList = new ArrayList<>();

    public WeatherDataImporter(WeatherParser weatherParser) {
        this.weatherParser = weatherParser;
    }

    @PostConstruct
    public void init() {
        load("OBS_ASOS_TIM_20260409184716.csv"); // assuming file is moved to resources or accessible from root
    }

    public void load(String filePath) {
        // Read file using EUC-KR for KMA data
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                new FileInputStream(filePath), Charset.forName("EUC-KR")))) {

            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) { // Skip header row
                    isHeader = false;
                    continue;
                }

                Weather weather = weatherParser.parse(line);
                if (weather != null) {
                    save(weather);
                }
            }

            System.out.println("Data loading completed. Total records: " + weatherDataList.size());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void save(Weather weather) {
        weatherDataList.add(weather);
    }

    public List<Weather> getAllWeatherData() {
        return weatherDataList;
    }
}
