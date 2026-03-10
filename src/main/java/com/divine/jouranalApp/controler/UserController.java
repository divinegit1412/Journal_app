package com.divine.jouranalApp.controler;
import com.divine.jouranalApp.api.response.WeatherResponse;
import com.divine.jouranalApp.cache.AppCache;
import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.repository.UserEntryRepository;
import com.divine.jouranalApp.service.UserEntryService;
import com.divine.jouranalApp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserEntryService userEntryService;
    @Autowired
    private WeatherService weatherService;
    @Autowired
    private UserEntryRepository userEntryRepository;
    @Autowired
    private AppCache appCache;


    @GetMapping("/get")
    private ResponseEntity<?> getalluser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse = weatherService.getWeather("Bhopal" );
        String greetings = "";
        if (weatherResponse != null) {
           greetings = ",Weather feels Like" + weatherResponse.getCurrent().getFeelslike();
        }
        return new ResponseEntity<>("hii" + authentication.getName() + greetings, HttpStatus.OK );
    }


    @PutMapping
    private ResponseEntity<?> updateUser (@RequestBody UserEntry userEntry ) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        UserEntry userInDb = userEntryService.findbyUsername(username);
        userInDb.setUsername(userEntry.getUsername());
        userInDb.setPassword(userEntry.getPassword());
        userEntryService.saveNewUser(userInDb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @DeleteMapping
    public ResponseEntity<?> deleteByUsername(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userEntryRepository.deleteByUsername( authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}