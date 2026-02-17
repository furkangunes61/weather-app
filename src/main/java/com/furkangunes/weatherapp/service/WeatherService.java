package com.furkangunes.weatherapp.service;

import com.furkangunes.weatherapp.dto.WeatherResponse;

public interface WeatherService {
    WeatherResponse getWeather(String city);
}
