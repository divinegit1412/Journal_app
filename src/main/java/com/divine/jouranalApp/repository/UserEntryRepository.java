package com.divine.jouranalApp.repository;

import com.divine.jouranalApp.entity.JournalEntry;
import com.divine.jouranalApp.entity.UserEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface UserEntryRepository extends MongoRepository<UserEntry, ObjectId> {
    UserEntry findByUsername (String username);

    void deleteByUsername(String name);

    UserEntry findByusername(String username);
}
