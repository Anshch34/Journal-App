package com.first.journal.Controller;

import com.first.journal.Entity.JournalEntry;
import com.first.journal.Entity.Users;
import com.first.journal.Repo.UserRepo;
import com.first.journal.Service.JournalService;
import com.first.journal.Service.UserService;
import com.first.journal.Service.WeatherService;
import com.first.journal.apiresponse.WeatherResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@Tag(name="User-APIs")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private WeatherService weatherService;

     @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody Users users){
         Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
         String userName = authentication.getName();

         Users userInDb = userService.findByUserName(userName);

           userInDb.setUserName(users.getUserName());
           userInDb.setPassword(users.getPassword());
           userService.saveNewEntry(userInDb);
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
     }

     @DeleteMapping
    public ResponseEntity<?> deleteUserById(@RequestBody Users users){
         Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
         userRepo.deleteByUserName(authentication.getName());
         return new ResponseEntity<>(HttpStatus.NO_CONTENT);
     }

    @GetMapping
    public ResponseEntity<?> greeting(){
         Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
         WeatherResponse weatherResponse = weatherService.getWeather("London,uk");
         String greeting = "";
         if(weatherResponse!=null){
             WeatherResponse.Main main = weatherResponse.getMain();

             greeting = " Weather: Temp=" + main.getTemp() + "°C"
                     + ", Feels Like=" + main.getFeels_like() + "°C"
                     + ", Humidity=" + main.getHumidity() + "%";
         }
         return new ResponseEntity<>("Hi "+authentication.getName()+greeting,HttpStatus.OK); }
}
