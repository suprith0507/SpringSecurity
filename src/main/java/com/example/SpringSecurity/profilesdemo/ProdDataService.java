package com.example.SpringSecurity.profilesdemo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod") //if you have one profile as dev in the other dev profile class and no profile here. then it will consider this as default profile
//if you mention profile with every child bean then you need to be particular and set the environment to dev or test or prod
//value inside @profile is case sensitive. if you pass Prod it wont match.
public class ProdDataService  implements  DataService{
    @Override
    public String getData() {
        return "Prod Data";
    }
}
