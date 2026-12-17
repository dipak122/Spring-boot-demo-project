package com.example.journalAPP.controller;

import com.example.journalAPP.Entity.JournalEntry;
import com.example.journalAPP.Entity.User;
import com.example.journalAPP.Service.JournalEntryService;
import com.example.journalAPP.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {
    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    public JournalEntryControllerV2() {
        System.out.println("I am in JournalEntryControllerV2 constructor");
    }

    @GetMapping("/getuser")
    public ResponseEntity<?> getAllJournalEntriesOfUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUserName(username);
        List<JournalEntry> allList = user.getJournalEntryList();
        if (!allList.isEmpty()) return new ResponseEntity<>(allList, HttpStatus.FOUND);
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    //    No longer needed because journal entry will be dependent on user
//    @PostMapping
//    public ResponseEntity<JournalEntry> createJournalEntry(@RequestBody JournalEntry j){
//        try {
//            j.setDate(LocalDateTime.now());
//            journalEntryService.saveJournalEntry(j);
//            return new ResponseEntity<>(j, HttpStatus.CREATED);
//        }catch(Exception e){
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//
//    }
    @GetMapping
    public ResponseEntity<List<JournalEntry>> getALL() {
        if (journalEntryService.getAll().isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(journalEntryService.getAll(), HttpStatus.OK);
    }


    @GetMapping("/id/{myid}")
    public ResponseEntity<Optional<JournalEntry>> getJournalEntryByID(@PathVariable ObjectId myid) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUserName(username);
        List<JournalEntry> collect = user.getJournalEntryList().stream().filter(x -> x.getId().equals(myid)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            Optional<JournalEntry> journalEntry = journalEntryService.getById(myid);
            if (journalEntry.isPresent()) {
                return new ResponseEntity<>(journalEntry, HttpStatus.FOUND);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

//    This is not valid as journal entries is depended on user
//    @DeleteMapping("/id/{myid}")
//    public ResponseEntity<Optional<JournalEntry>>  deleteJournalEntry(@PathVariable ObjectId myid) {
//        Optional<JournalEntry> journalEntry = journalEntryService.getById(myid);
//        if (journalEntry.isPresent()) {
//            journalEntryService.deleteById(myid);
//            return new ResponseEntity<>(journalEntry, HttpStatus.ACCEPTED);
//        } else {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//    }

    @DeleteMapping("/id/{myid}")
    public ResponseEntity<Optional<JournalEntry>> deleteJournalEntryById(@PathVariable ObjectId myid) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        if (journalEntryService.deleteById(myid, username))
            return new ResponseEntity<>(HttpStatus.OK);
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @PostMapping
    public ResponseEntity<?> createEntry(@RequestBody JournalEntry myEntry) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            journalEntryService.saveEntry(myEntry, username);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @PutMapping("/id/{myid}")
    public ResponseEntity<?> updateJournalEntry(@PathVariable ObjectId myid, @RequestBody JournalEntry newEntry) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUserName(username);
        List<JournalEntry> collect = user.getJournalEntryList().stream().filter(x -> x.getId().equals(myid)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            Optional<JournalEntry> journalEntry = journalEntryService.getById(myid);
            if (journalEntry.isPresent()) {
                JournalEntry old = journalEntry.get();
                System.out.println(old);
                old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().isEmpty() ? newEntry.getTitle() : old.getTitle());
                old.setContent(newEntry.getContent() != null && newEntry.getContent().isEmpty() ? old.getContent() : newEntry.getContent());
                journalEntryService.saveEntry(old);
                return new ResponseEntity<>(old, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
