package com.practice.controller;

import com.practice.service.DeclarativeAccountService;
import com.practice.service.ProgrammaticAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v2/transfer")
public class TransferCompareController {

    @Autowired
    private ProgrammaticAccountService programmaticService;

    @Autowired
    private DeclarativeAccountService declarativeService;

    @PostMapping("/programmatic")
    public String transferProgrammatic(@RequestParam Long fromId,
                                       @RequestParam Long toId,
                                       @RequestParam double amount) {
        programmaticService.transfer(fromId, toId, amount);
        return "Programmatic transfer completed.";
    }

    @PostMapping("/declarative")
    public String transferDeclarative(@RequestParam Long fromId,
                                      @RequestParam Long toId,
                                      @RequestParam double amount) {
        declarativeService.transfer(fromId, toId, amount);
        return "Declarative transfer completed.";
    }
}