package com.example.journalAPP.Service;

import com.example.journalAPP.api.resource.WeatherResponse;
import com.example.journalAPP.cache.AppCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    @Value("${weather_api_key}") // this value is set in application.properties file
    private String api_key;

    @Autowired
    private AppCache appCache;
//    private  static final String API="https://api.weatherapi.com/v1/forecast.json?key=API_KEY=&q=CITY";

    @Autowired
    private RestTemplate restTemplate;
    public WeatherResponse getWeather(String city){
        String final_API = appCache.APP_CACHE.get("weather_api").replace("<api_key>",api_key).replace("<city>","Mumbai");
         ResponseEntity<WeatherResponse> response = restTemplate.exchange(final_API, HttpMethod.GET,null, WeatherResponse.class);
        WeatherResponse body = response.getBody();
        return body;
    }

}
