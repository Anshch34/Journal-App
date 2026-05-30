package com.first.journal.cache;

import com.first.journal.Entity.ConfigEntity;
import com.first.journal.Repo.ConfigRepo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

@Autowired
private ConfigRepo configRepo;

public Map<String, String> APPCACHE = new HashMap<>();

@PostConstruct
    public void init() {
    List<ConfigEntity> all = configRepo.findAll();
    all.forEach(configEntity -> {
        APPCACHE.put(configEntity.getKey(), configEntity.getValue());
    });

}

}
