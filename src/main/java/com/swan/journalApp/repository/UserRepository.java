package com.swan.journalApp.repository;

import com.swan.journalApp.entity.JournalEntry;
import com.swan.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String userName);
}
