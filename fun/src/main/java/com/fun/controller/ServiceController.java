package com.fun.controller;

import java.util.concurrent.Callable;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculator")
public class ServiceController {

    @GetMapping("/add")
    public ResponseEntity<String> add() throws InterruptedException {
        System.out.println("Request received at ServiceController - /calculator/add");

        // Intentionally slow
        Thread.sleep(5000); // 5 seconds

        return ResponseEntity.ok("Response from ServiceController - /calculator/add");
    }
	
//	 @GetMapping("/add")
//	    public Callable<ResponseEntity<String>> add() {
//
//	        return () -> {
//	            System.out.println("Request received at ServiceController");
//
//	            Thread.sleep(5000); // long task
//
//	            return ResponseEntity.ok("Response from ServiceController");
//	        };
//	    }
}
