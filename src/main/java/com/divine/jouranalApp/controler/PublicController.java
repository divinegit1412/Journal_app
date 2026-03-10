package com.divine.jouranalApp.controler;

import com.divine.jouranalApp.Utilis.JwtUtil;
import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.service.UserDetailServiceImpl;
import com.divine.jouranalApp.service.UserEntryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserEntryService userEntryService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailServiceImpl userDetailService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping ("/health-check")
    public String healthcheck(){
        return "ok";
    }

    @PostMapping("/signup")
    private boolean signup(@RequestBody UserEntry userEntry) {
        userEntryService.saveNewUser(userEntry);
        return true;
    }
    @PostMapping("/login")
    private ResponseEntity<String> login(@RequestBody UserEntry userEntry) {
      try{
          authenticationManager.authenticate
                  (new UsernamePasswordAuthenticationToken(userEntry.getUsername(), userEntry.getPassword()));
    UserDetails userDetails =  userDetailService.loadUserByUsername(userEntry.getUsername());
    String jwt = jwtUtil.generateToken(userDetails.getUsername());
    return new ResponseEntity<>(jwt , HttpStatus.OK);

      }catch (Exception e){
          log.error("Exception occured while createAuthenticationtoken ", e);
          return new ResponseEntity<>( "Incorrect username or password",HttpStatus.UNAUTHORIZED);
      }

    }
}
