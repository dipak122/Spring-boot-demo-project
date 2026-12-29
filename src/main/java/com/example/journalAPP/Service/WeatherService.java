package com.example.journalAPP.Service;

import com.example.journalAPP.api.resource.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherService {
    private  static final String api_key="1dd3af43e0e6457eb4f50847262812";
    private  static final String API="https://api.weatherapi.com/v1/forecast.json?key=API_KEY=&q=CITY";

    @Autowired
    private RestTemplate restTemplate;
    public WeatherResponse getWeather(String city){
        String final_API = "https://api.weatherapi.com/v1/forecast.json?key="+api_key+"&q=Mumbai";
         ResponseEntity<WeatherResponse> response = restTemplate.exchange(final_API, HttpMethod.GET,null, WeatherResponse.class);
        WeatherResponse body = response.getBody();
        return body;
    }
//    https://api.weatherapi.com/v1/forecast.json?key=&q=delhi
}
