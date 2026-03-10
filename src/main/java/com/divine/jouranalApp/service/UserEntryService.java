package com.divine.jouranalApp.service;


import com.divine.jouranalApp.entity.UserEntry;

import com.divine.jouranalApp.repository.UserEntryRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserEntryService {

    @Autowired
    private UserEntryRepository userEntryRepository;

    //    private static final Logger logger = LoggerFactory.getLogger(UserEntryService.class);


    private static final PasswordEncoder passwordEncoder =new BCryptPasswordEncoder() ;

    public boolean saveNewUser(UserEntry userEntry){
      try{
          userEntry.setPassword(passwordEncoder.encode(userEntry.getPassword()));
          userEntry.setRoles(Arrays.asList("USER"));
          userEntryRepository.save(userEntry);
          return true;
      }catch(Exception e){
          log.info("fattttth");
          return false;
      }
    }


    public void saveNewAdmin(UserEntry userEntry){
        userEntry.setPassword(passwordEncoder.encode(userEntry.getPassword()));
        userEntry.setRoles(Arrays.asList("USER","ADMIN"));
        userEntryRepository.save(userEntry);
    }
    public void saveUser(UserEntry userEntry){
        userEntryRepository.save(userEntry);
    }

    public List<UserEntry> getall(){
        return userEntryRepository.findAll();
    }

    public  Optional<UserEntry> findbyId(ObjectId id) {
        return userEntryRepository.findById(id);
    }

    public UserEntry findbyUsername(String username){
       return userEntryRepository.findByusername(username);
    }
}
