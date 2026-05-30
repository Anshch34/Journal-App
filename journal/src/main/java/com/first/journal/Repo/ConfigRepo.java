package com.first.journal.Repo;

import com.first.journal.Entity.ConfigEntity;
import com.first.journal.Entity.Users;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface ConfigRepo extends MongoRepository<ConfigEntity, ObjectId> {


}

