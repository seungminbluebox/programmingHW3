package com.dankook.ac.kr.weather.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Weather {
    private LocalDateTime observationTime; // 관측 시간 (일시)
    private String location;               // 관측 지점 (지점명)
    private Double temperature;            // 기온(°C)
    private Double precipitation;          // 강수량(mm)
    private String precipitationType;      // 강수 형태 (데이터에 없을 경우 빈 값)
    private Double humidity;               // 습도(%)
    private Double windDirection;          // 풍향(16방위)
    private Double windSpeed;              // 풍속(m/s)
    private Double maxWindSpeed;           // 최대 풍속 (데이터에 없을 경우 풍속과 동일하게 처리하거나 빈 값)
}
