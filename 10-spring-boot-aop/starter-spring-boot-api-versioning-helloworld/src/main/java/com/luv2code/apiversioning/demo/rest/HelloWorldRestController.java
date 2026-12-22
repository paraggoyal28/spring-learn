package com.luv2code.apiversioning.demo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/{version}/hello")
public class HelloWorldRestController {

    @GetMapping(version = "1")
    public String helloV1() {
        return "Hello World From api v1";
    }

    @GetMapping(version = "2")
    public String helloV2() {
        return "Howdy World From api v2";
    }

    @GetMapping(version = "3")
    public String helloV3() {
        return "Hey Hey World From api v3";
    }

}
