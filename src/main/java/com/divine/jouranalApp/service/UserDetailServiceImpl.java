package com.divine.jouranalApp.service;

import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.repository.UserEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    @Autowired
    private UserEntryRepository userEntryRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntry userEntry = userEntryRepository.findByusername(username);
        if(username != null){
           UserDetails userDetails = org.springframework.security.core.userdetails.User
                   .builder()
                   .username(userEntry.getUsername())
                   .password(userEntry.getPassword())
                   .roles(userEntry.getRoles().toArray(new String[0]))
                   .build();

            return userDetails;

        }
        return null;
    }
}
