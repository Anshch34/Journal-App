package com.first.journal.Controller;

import com.first.journal.DTO.UserDTO;
import com.first.journal.Entity.Users;
import com.first.journal.Service.UserDetailsServiceImpl;
import com.first.journal.Service.UserService;
import com.first.journal.utils.JwtUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/public")
@Tag(name="Public-APIs")
public class PublicController {

    @Autowired
    private JwtUtils jwtUtils;


    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private UserDetailsServiceImpl userDetailsService ;

    @GetMapping("/hc")
    public String health(){
        return "OK";
    }

    @PostMapping("/signup")
    public void signup(@RequestBody UserDTO userDTO){
        Users newUser = new Users();
        newUser.setEmail(userDTO.getEmail());
        newUser.setPassword(userDTO.getPassword());
        newUser.setUserName(userDTO.getUserName());
        newUser.setSentimentAnalysis(userDTO.isSentimentAnalysis());
        userService.saveNewEntry(newUser);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Users users){
        try {
            Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(users.getUserName(), users.getPassword()));
            UserDetails userDetails = userDetailsService.loadUserByUsername(users.getUserName());
          String jwt =  jwtUtils.generateToken(userDetails.getUsername());
          return new ResponseEntity<>(jwt, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Exception occurred while createAuthenticationToken ", e);
            throw new RuntimeException(e);
        }

    }


}
