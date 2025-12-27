package com.examly.springapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.service.AttendanceService;

@RestController
@RequestMapping("/api/Attendance")
public class AttendanceController{
    @GetMapping("/{id}")
    String getAttendance(@PathVariable int id){
        return "Attendance :" +id;
    }
   
}
