package org.taskmanager.taskmanager.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/TestMap")
public class TestMap {
    String map = "YO WORKED";

    @GetMapping
    public String getMap(){
        return map;
    }
}
