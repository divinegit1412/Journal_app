package com.divine.jouranalApp.repository;

import com.divine.jouranalApp.entity.ConfigJournalAppEntity;
import com.divine.jouranalApp.entity.UserEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface ConfigJournalAppRepository extends MongoRepository<ConfigJournalAppEntity, ObjectId> {

}
