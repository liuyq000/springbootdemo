package org.demo.controller;


import org.demo.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class demo {
    @Autowired
    HelloService helloService;

    @GetMapping("hello")
    public String hello(String name) {
       return helloService.sayHellAtguigu(name);
    }

}
