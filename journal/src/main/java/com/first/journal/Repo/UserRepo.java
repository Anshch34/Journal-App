package com.first.journal.Repo;

import com.first.journal.Entity.JournalEntry;
import com.first.journal.Entity.Users;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


    public interface UserRepo extends MongoRepository<Users, ObjectId> {

        Users findByUserName(String userName);
        void deleteByUserName(String userName);
    }

