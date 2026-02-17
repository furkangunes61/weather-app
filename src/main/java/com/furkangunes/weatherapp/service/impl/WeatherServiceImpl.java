package com.furkangunes.weatherapp.service.impl;

import com.furkangunes.weatherapp.client.WeatherApiClient;
import com.furkangunes.weatherapp.dto.OpenWeatherResponse;
import com.furkangunes.weatherapp.dto.WeatherResponse;
import com.furkangunes.weatherapp.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WeatherServiceImpl implements WeatherService {


    private final WeatherApiClient weatherApiClient;

    @Override
    public WeatherResponse getWeather(String city) {
        OpenWeatherResponse raw = weatherApiClient.fetchWeather(city);

        return WeatherResponse.builder()
                .city(raw.getName())
                .temperature(raw.getMain().getTemp())
                .feelsLike(raw.getMain().getFeels_like())
                .humidity(raw.getMain().getHumidity())
                .windSpeed(raw.getWind().getSpeed())
                .description(raw.getWeather().get(0).getDescription())
                .build();
    }
}
