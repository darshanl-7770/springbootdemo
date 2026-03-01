package com.nginx.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NginxController {

    @GetMapping("/hi")
    public String hi(HttpServletRequest request) {
        System.out.println("request coming from " + request.getRemoteAddr());
        return "Hello Nginx! from port " + request.getLocalPort();
    }
}
