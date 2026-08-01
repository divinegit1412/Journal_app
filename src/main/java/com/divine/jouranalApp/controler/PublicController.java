package com.divine.jouranalApp.controler;

import com.divine.jouranalApp.Utilis.JwtUtil;
import com.divine.jouranalApp.dto.UserDTO;
import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.service.UserDetailServiceImpl;
import com.divine.jouranalApp.service.UserEntryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Public API", description = "Endpoints open to all users (authentication, health check)")
public class PublicController {

    @Autowired
    private UserEntryService userEntryService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailServiceImpl userDetailService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/health-check")
    @Operation(summary = "Check API Health", description = "Returns the status of the API services.")
    public String healthcheck() {
        return "ok";
    }

    @PostMapping("/signup")
    @Operation(summary = "Register a new user", description = "Creates a new user account in the system.")
    public ResponseEntity<?> signup(@RequestBody UserDTO userDto) {

        // 1. Create the Entity container
        UserEntry newUserEntity = new UserEntry();

        // 2. Map the data from DTO -> Entity
        newUserEntity.setEmail(userDto.getEmail());
        newUserEntity.setPassword(userDto.getPassword());
        newUserEntity.setUsername(userDto.getUsername());
        newUserEntity.setSentimentAnalysis(userDto.isSentimentAnalysis());
        // 3. Save the Entity
        userEntryService.saveNewUser(newUserEntity);

        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @Operation(summary = "User Login", description = "Authenticates a user and returns a JWT token.")
    public ResponseEntity<String> login(@RequestBody UserDTO userDto) {
        System.out.println(userDto.getUsername());
        try {
            // Using userDto instead of userEntry here
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userDto.getUsername(), userDto.getPassword())
            );

            UserDetails userDetails = userDetailService.loadUserByUsername(userDto.getUsername());
            String jwt = jwtUtil.generateToken(userDetails.getUsername());

            return new ResponseEntity<>(jwt, HttpStatus.OK);


        }
        catch (Exception e) {
            log.error("Login failed for user: {}", userDto.getUsername(), e);
            return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
        }
        }
    }
