package com.divine.jouranalApp.controler;


import com.divine.jouranalApp.Utilis.JwtUtil;
import com.divine.jouranalApp.repository.UserEntryRepository;
import com.divine.jouranalApp.service.GoogleAuthService;
import com.divine.jouranalApp.service.UserDetailServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
@Slf4j
@RequestMapping("/auth/google")
public class GoogleAuthController {

    @Autowired
    private GoogleAuthService googleAuthService;

    @Autowired
    private UserDetailServiceImpl userDetailService;

    @Autowired
    private PasswordEncoder passwordEncoder ;

    @Autowired
    private UserEntryRepository userEntryRepository;

    @Autowired
    private JwtUtil  jwtUtil;

    @GetMapping("/callback")
    public ResponseEntity<?> handleGooglecallback(@RequestParam String code){

        try {

            ResponseEntity<Map> response = googleAuthService.sync(code);

            if (response.getStatusCode() == HttpStatus.OK) {

                Map<String, Object> userInfo = response.getBody();

                String email = (String) userInfo.get("email");

                UserDetails userDetails = null;

                try {
                    userDetails = userDetailService.loadUserByUsername(email);
                } catch (Exception e) {
                    userDetails = null;
                }

                if (userDetails == null) {
                  googleAuthService.createAccount(email);
                }

                String jwtToken = jwtUtil.generateToken(email);
                return ResponseEntity.ok(Collections.singletonMap("jwtToken", jwtToken)
                );
            }
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

        } catch (Exception e) {
            e.printStackTrace();
            log.error("Exception occured while handleGoogleCallback", e);

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

}
