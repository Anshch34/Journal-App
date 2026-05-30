package com.first.journal.Service;

import com.first.journal.Entity.JournalEntry;
import com.first.journal.Entity.Users;
import com.first.journal.Repo.JournalRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalService {
    @Autowired
    private JournalRepo journalRepo;

    @Autowired
    private UserService userService;

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String userName){
        try {
            Users users = userService.findByUserName(userName);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalRepo.save(journalEntry);
            users.getJournalEntries().add(saved);
            userService.saveUser(users);
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException(e);
        }
    }

    public void saveEntry(JournalEntry journalEntry){
       journalRepo.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalRepo.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id) {
        return journalRepo.findById(id);
    }
@Transactional
    public boolean deleteById(ObjectId id, String userName){
        boolean removed = false;
    try {
        Users users = userService.findByUserName(userName);
        removed = users.getJournalEntries().removeIf(x -> x.getId().equals(id));
        if(removed) {
            userService.saveUser(users);
            journalRepo.deleteById(id);
        }
        return removed;
    } catch (Exception e) {
        System.out.println(e);
        throw new RuntimeException(e);
    }

}


}
