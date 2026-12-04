package com.example.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MobileController {
 @GetMapping("/validate")
 public String validate(@RequestParam String number) {
 if (number.matches("[6-9][0-9]{9}")) {
 return "Valid Mobile Number";
 } else {
 return "Invalid Mobile Number";
 }
 }
}