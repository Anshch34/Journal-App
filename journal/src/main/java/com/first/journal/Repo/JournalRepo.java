package com.first.journal.Repo;

import com.first.journal.Entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.io.ObjectInput;

public interface JournalRepo extends MongoRepository<JournalEntry, ObjectId> {

}
