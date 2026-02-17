package com.furkangunes.weatherapp.client;

import com.furkangunes.weatherapp.dto.OpenWeatherResponse;
import com.furkangunes.weatherapp.exception.CityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class WeatherApiClient {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate;

    public OpenWeatherResponse fetchWeather(String city) {
        String url = apiUrl + "?q=" + city + "&appid=" + apiKey + "&units=metric&lang=tr";
        try {
            return restTemplate.getForObject(url, OpenWeatherResponse.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new CityNotFoundException(city + " şehri bulunamadı.");
        }
    }
}