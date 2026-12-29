package com.example.journalAPP.controller;

import com.example.journalAPP.Entity.JournalEntry;
import com.example.journalAPP.Entity.User;
import com.example.journalAPP.Repository.UserRepository;
import com.example.journalAPP.Service.JournalEntryService;
import com.example.journalAPP.Service.UserService;
import com.example.journalAPP.Service.WeatherService;
import com.example.journalAPP.api.resource.WeatherResponse;
import lombok.Getter;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private JournalEntryService journalEntryService;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WeatherService weatherService;

    public UserController() {
        System.out.println("I am in UserController constructor");
    }

    @PutMapping
    public ResponseEntity<?> UpdateUser(@RequestBody User user){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User userInDB = userService.findByUserName(username);
            userInDB.setUserName(!user.getUserName().equals(username) ?  user.getUserName(): username);
            userInDB.setPassword(user.getPassword());
            userService.saveEntry(userInDB);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/{username}")
    public ResponseEntity<?> getAllJournalEntriesOfUser(@PathVariable String username){
        User user=userService.findByUserName(username);
        List<JournalEntry> all=user.getJournalEntryList();
        if(!all.isEmpty())return new ResponseEntity<>(all,HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PostMapping("/{username}")
    public ResponseEntity<?> createEntry(@RequestBody JournalEntry journalEntryObj,@PathVariable String username)
    {
        journalEntryService.saveEntry(journalEntryObj,username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @DeleteMapping()
    public ResponseEntity<?> deleteUser(){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?>  weather(){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse=weatherService.getWeather("Mumbai");
        String greetings="";
        if(weatherResponse!=null){
            greetings= ", Weather feels like  i am in "+weatherResponse.getLocation().getCountry();
        }
        return new ResponseEntity<>("Hi "+ authentication.getName()+greetings, HttpStatus.OK);
    }

}