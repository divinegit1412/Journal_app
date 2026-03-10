package com.divine.jouranalApp.controler;

import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.service.UserEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {


    @Autowired
    private UserEntryService userEntryService;

    @GetMapping("/all-users")
    public ResponseEntity<?> getallusers (){
        List<UserEntry> all = userEntryService.getall();
        if(all != null && !all.isEmpty()){
            return new ResponseEntity<>(all , HttpStatus.OK);
        }
        return new ResponseEntity<>(all , HttpStatus.NOT_FOUND);
    }

    @PostMapping("/create-admin-user")
    public void addAdmin(@RequestBody UserEntry userEntry) {
        userEntryService.saveNewAdmin(userEntry);

    }
}
