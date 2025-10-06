package com.example.demo.controller;

import com.example.demo.service.TestService;
import com.example.demo.model.Test;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {

    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping
    public List<Test> test() {
        return testService.getAllTests();
    }

    @PostMapping
    public Test createTest(@RequestBody Test test) {
        return testService.addTest(test);
    }

    @PutMapping
    public Test updateTest(@RequestBody Test test) {
        return testService.updateTest(test);
    }

    @DeleteMapping("/{id}")
    public void deleteTest(@PathVariable Integer id) {
        testService.deleteTest(id);
    }
}
