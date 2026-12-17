package com.example.journalAPP.service;

import com.example.journalAPP.Entity.User;
import com.example.journalAPP.Repository.UserRepository;
import com.example.journalAPP.Service.UserService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    @BeforeEach
    void setUpRunBeforeEachMethod(){
        System.out.println("Each time before a method called");
    }

    @BeforeAll
    static void setUpRunBeforeAllMethod(){
        System.out.println("One time before a method called");
    }

    @AfterAll
    static void cleanUpRunAfterAllMethod(){
        System.out.println("will run like finally block");
    }

    @AfterEach
    void cleanUpRunAfterEachMethodCall(){
        System.out.println("Will run after each method call");
    }

    @ParameterizedTest
    @ArgumentsSource(UserArgumentProvider.class)
    public void testUserCred(User user){
        assertTrue(userService.saveEntry(user));
    }

    @Disabled
    @Test
    public void testFindByUserName(){
        assertEquals(4,2+2);
        assertTrue(5>2);
        assertNotNull(userRepository.findByUserName("dipak"));
    }

//@CsvSource({
//        "ram",
//        "shyam",
//        "dipak"
//})
@ParameterizedTest
@ValueSource(strings = {
        "ram",
        "shyam",
        "dipak"
})
    public void testFindByUserName1(String name){
        assertEquals(4,2+2);
        assertTrue(5>2);
        assertNotNull(userRepository.findByUserName(name));
    }

    @ParameterizedTest
    @CsvSource({
            "1,2,-1",
            "100,20,80",
            "20,5,6"
    })
    public void test(int expected,int b, int a){
        assertEquals(expected,a+b);
    }
}
