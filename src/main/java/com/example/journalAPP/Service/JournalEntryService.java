package com.example.journalAPP.Service;

import com.example.journalAPP.Entity.JournalEntry;
import com.example.journalAPP.Entity.User;
import com.example.journalAPP.Repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    public JournalEntryService(){
        System.out.println("I am in JournalEntryService constructor");
    }
    @Autowired
    private JournalEntryRepository journalEntryRepository;
    @Autowired
    private UserService userService;

    @Transactional
    public void  saveEntry(JournalEntry journalEntry, String username){
        try{
            User user=userService.findByUserName(username);
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntryList().add(saved);
            userService.saveUserOnly(user);
        }
        catch(Exception e){
//            System.out.println(e);
//            logger.info("hahahahahahahahahhahahah");
            throw new RuntimeException("An error has occured while saving entry ",e);
        }

    }
    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getById(ObjectId id){
        return journalEntryRepository.findById(String.valueOf(id));
    }

    public boolean isThisExist(ObjectId myid){
        return journalEntryRepository.existsById(String.valueOf(myid));
    }

    @Transactional
    public boolean deleteById(ObjectId id,String username){
        boolean removed=false;
        try{
            User user=userService.findByUserName(username);
            removed= user.getJournalEntryList().removeIf( s -> s.getId().equals(id));
            if(removed) {
                userService.saveUserOnly(user);
                journalEntryRepository.deleteById(String.valueOf(id));
            }

        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("An error had occured",e);
        }
        return removed;

    }
}
