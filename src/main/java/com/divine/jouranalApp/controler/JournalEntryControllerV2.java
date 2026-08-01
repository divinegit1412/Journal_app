package com.divine.jouranalApp.controler;
import com.divine.jouranalApp.dto.JournalDto;
import com.divine.jouranalApp.dto.UserDTO;
import com.divine.jouranalApp.entity.JournalEntry;
import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.service.JournalEntryService;
import com.divine.jouranalApp.service.UserEntryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/journal")
@Tag(name = "Journal Entries", description = "CRUD operations for journals")
public class JournalEntryControllerV2 {

   @Autowired
   private JournalEntryService journalEntryService;

   @Autowired
   private UserEntryService userEntryService;



    @GetMapping
    public ResponseEntity<?> getAllJouranlEntriesofUser() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        UserEntry userEntry = userEntryService.findbyUsername(username);

        List<JournalEntry> all = userEntry.getJournal_entries();

        if (all != null && !all.isEmpty()) {

            List<JournalDto> response = all.stream()
                    .map(JournalDto::new)
                    .toList();

            return ResponseEntity.ok(response);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    @Operation(summary = "Create Entry", description = "Create a new journal entry for loggedin user")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry ) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            myEntry.setDate(LocalDateTime.now());
            journalEntryService.saveEntry(myEntry , username);
            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
        } catch (Exception E) {
            return new ResponseEntity<>( HttpStatus.BAD_REQUEST);
        }
    }



    @GetMapping("/id/{myId}")
    @Operation(summary = "Get Entry By ID", description = "Returns the entry of user of any particular ID")
    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        UserEntry userEntry = userEntryService.findbyUsername(username);
        List<JournalEntry> collect = userEntry.getJournal_entries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty()){
            Optional<JournalEntry> journalEntry = journalEntryService.findbyId(myId);
            if(journalEntry.isPresent()){
                return ResponseEntity.ok(journalEntry.get());
            }

        }

        return ResponseEntity.notFound().build();

    }
    @DeleteMapping("/id/{myId}")
    @Operation(summary = "Delete Entry By ID", description = "Delete particular jouranl entry of user by ID")
    public ResponseEntity<Void> deleteJournalEntryById(
            @PathVariable ObjectId myId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        journalEntryService.deleteJournalbyId(myId, username);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/id/{myId}")
    @Operation(summary = "Update Entry By Id", description = "Update the journal entry by ID")
    public ResponseEntity<?> updateJournalEntryByid(
            @PathVariable ObjectId myId ,
            @RequestBody JournalEntry newEntry) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        UserEntry userEntry = userEntryService.findbyUsername(username);
        List<JournalEntry> collect = userEntry.getJournal_entries().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            Optional<JournalEntry> journalEntry = journalEntryService.findbyId(myId);
            if (journalEntry.isPresent()) {
                JournalEntry old = journalEntry.get();
                old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
                old.setContent(newEntry.getContent() != null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent());
                journalEntryService.saveEntry(old);
                return new ResponseEntity<>(old, HttpStatus.OK);
            }

        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }



}
