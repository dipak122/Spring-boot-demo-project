package com.example.journalAPP.Service;

import com.example.journalAPP.Entity.User;
import com.example.journalAPP.Repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class UserService {

    public UserService(){
        System.out.println("I am in UserService constructor");
    }
    @Autowired
    private UserRepository userRepository;
    private final PasswordEncoder passwordEncoder =new BCryptPasswordEncoder();

    public boolean  saveEntry(User user){
        try{
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            userRepository.save(user);
            return true;
        } catch (Exception e) {
            log.info("hahahahahahahahaha");
            log.warn("hahahahahahahahaha");
            log.error("Error occured for {}",user.getUserName(),e);
            log.debug("hahahahahahahahaha");
            log.trace("hahahahahahahahaha");
            log.error("hahahahahahahahahaha");

System.out.println(e);
//            throw new RuntimeException(e);
            return false;
        }

    }

    public void  saveAdmin(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER","ADMIN"));
        userRepository.save(user);
    }

    public void saveUserOnly(User user){
        userRepository.save(user);
    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public Optional<User> getById(ObjectId id){
        return userRepository.findById(id);
    }

    public boolean isThisExist(ObjectId myid){
        return userRepository.existsById(myid);
    }

    public void deleteById(ObjectId id){
        userRepository.deleteById(id);
    }
    public User findByUserName(String username){
        return userRepository.findByUserName(username);
    }
}
