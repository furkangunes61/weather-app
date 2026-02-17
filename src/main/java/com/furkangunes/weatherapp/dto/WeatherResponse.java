package com.furkangunes.weatherapp.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WeatherResponse {
    private String city; // şehir
    private double temperature; // sıcaklık
    private double feelsLike; // hissedilen sıcaklık
    private int humidity; // nem oranı
    private double windSpeed; // rüzgar hızı (m/s)
    private String description; // hava durumu
}
