package com.first.journal.Service;

import com.first.journal.Entity.JournalEntry;
import com.first.journal.Entity.Users;
import com.first.journal.Repo.JournalRepo;
import com.first.journal.Repo.UserRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {
    @Autowired
    private UserRepo userRepo;
    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public void saveAdmin(Users users){
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        users.setRoles(Arrays.asList("USERS","ADMIN"));
        userRepo.save(users);
    }

    public void saveNewEntry(Users users){
        users.setPassword(passwordEncoder.encode(users.getPassword()));
        users.setRoles(Arrays.asList("USERS"));
        userRepo.save(users);
    }

    public void saveUser(Users users){
        userRepo.save(users);
    }

    public List<Users> getAll(){
        return userRepo.findAll();
    }

    public Optional<Users> findById(ObjectId id) {
        return userRepo.findById(id);
    }

    public void deleteById(ObjectId id){
        userRepo.deleteById(id);
    }
    public Users findByUserName(String userName){
        return userRepo.findByUserName(userName);
    }
}
