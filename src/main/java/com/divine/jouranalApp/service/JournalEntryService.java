package com.divine.jouranalApp.service;

import com.divine.jouranalApp.entity.JournalEntry;
import com.divine.jouranalApp.entity.UserEntry;
import com.divine.jouranalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;
    @Autowired
    private UserEntryService userEntryService;


    @Transactional
    public void saveEntry(JournalEntry journalEntry, String username){
    try {
        UserEntry userEntry = userEntryService.findbyUsername(username);
        JournalEntry saved = journalEntryRepository.save(journalEntry);
        userEntry.getJournal_entries().add(saved);
//         userEntry.setUsername(null);
        userEntryService.saveUser(userEntry);

    }catch (Exception e){
        System.out.println(e);

        throw new RuntimeException("an error Occured while saving the entry",e);
    }
    }

    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepository.save(journalEntry);

    }

    public List<JournalEntry> getall(){
        return journalEntryRepository.findAll();
    }

    public  Optional<JournalEntry> findbyId(ObjectId id) {
        return journalEntryRepository.findById(id);
    }

    @Transactional
    public void deleteJournalbyId(ObjectId id, String username){
        try {
            UserEntry userEntry = userEntryService.findbyUsername(username);
            boolean removed = userEntry.getJournal_entries().removeIf(x -> x.getId().equals(id));
            if (removed) {
                userEntryService.saveUser(userEntry);
                journalEntryRepository.deleteById(id);
            }
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("an error Occured while saving the entry",e);
        }
        }

    }

