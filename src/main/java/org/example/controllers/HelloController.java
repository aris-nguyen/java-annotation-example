package org.example.controllers;

import org.example.annotations.Controller;
import org.example.annotations.Get;

@Controller
public class HelloController {
    @Get("/hello")
    public void sayHello() {
        System.out.println("Hello!");
    }

    @Get("/hi")
    public void sayHi() {
        System.out.println("Hi!");
    }

    public void internal(){
        System.out.println("I'm internal");
    }
}
