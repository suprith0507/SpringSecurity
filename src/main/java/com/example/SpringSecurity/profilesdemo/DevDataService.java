package com.example.SpringSecurity.profilesdemo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")//value inside @profile is case-sensitive. if you pass Dev it won't match.
public class DevDataService implements  DataService{
    @Override
    public String getData() {
        return "Dev Data";
    }
}
