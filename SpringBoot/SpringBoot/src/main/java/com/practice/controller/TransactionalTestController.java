package com.practice.controller;

import com.practice.service.TransactionalDemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v3/tx")
public class TransactionalTestController {

    @Autowired
    private TransactionalDemoService demoService;

    @PostMapping("/class-level")
    public String testClassLevel(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double amount) throws Exception{
        demoService.classLevelTransaction(fromId, toId, amount);
        return "Done class-level";
    }

    @PostMapping("/method-level")
    public String testMethodLevel(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double amount) throws Exception {
        demoService.methodLevelCustomRollback(fromId, toId, amount);
        return "Done method-level";
    }

    @PostMapping("/internal-call")
    public String testInternalCall(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double amount) {
        demoService.callInternalMethod(fromId, toId, amount);
        return "Done internal call";
    }

    @PostMapping("/catch-exception")
    public String testCatchException(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double amount) {
        demoService.catchAndSuppress(fromId, toId, amount);
        return "Done catch exception";
    }

    @PostMapping("/manual-rollback")
    public String testManualRollback(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double amount) {
        demoService.manualRollback(fromId, toId, amount);
        return "Done manual rollback";
    }
}
