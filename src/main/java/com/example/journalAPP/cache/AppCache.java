package com.example.journalAPP.cache;

import com.example.journalAPP.Entity.Apis;
import com.example.journalAPP.Repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {
    @Autowired
    private WeatherRepository weatherRepository;
    public Map<String,String> APP_CACHE=new HashMap<>();

    @PostConstruct
    public void init(){
        List<Apis> all= weatherRepository.findAll();
        for(Apis a:all) {
            APP_CACHE.put(a.getKey(), a.getValue());
        }
    }
}
