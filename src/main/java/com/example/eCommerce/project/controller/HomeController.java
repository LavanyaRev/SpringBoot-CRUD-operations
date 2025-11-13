package com.example.eCommerce.project.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @RequestMapping("/")
    /**
    public String greet(){
        return "WELCOME HEYYYLOO";
    }
     in this case when we run the server will expect
     to see a file named WELCOME HEYYLOO and so we get an
     error - No static resource WELCOME HEYYYLOO.
*/

    //when we specify that @responsebody - the server knows that this iis the body and not the pag
    //we can also use RESTCONTROLLER instead of just CONTROLLER to skip this

    public String greet(){
        return "WELCOME HEYYYLOO";
    }

    //HERE WE ARE RETURNING DATA ONLY TO THE CLIENT AS IT REQUESTS /about
    @RequestMapping("/about")
    public String abo(){
        return "this is about me";

    }
}
