package com.divine.jouranalApp.controler;

import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.service.UserEntryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Tag(name = "Admin Operations", description = "Administrative tasks")
public class AdminController {


    @Autowired
    private UserEntryService userEntryService;

    @GetMapping("/all-users")
    @Operation(summary = "Get All Users", description = "Returns the profile of all existing users")
    public ResponseEntity<?> getallusers (){
        List<UserEntry> all = userEntryService.getall();
        if(all != null && !all.isEmpty()){
            return new ResponseEntity<>(all , HttpStatus.OK);
        }
        return new ResponseEntity<>(all , HttpStatus.NOT_FOUND);
    }

    @PostMapping("/create-admin-user")
    @Operation(summary = "Create Admin", description = "Assign the admin role to a existing user")
    public void addAdmin(@RequestBody UserEntry userEntry) {
        userEntryService.saveNewAdmin(userEntry);

    }
}
