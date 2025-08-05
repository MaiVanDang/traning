package com.practice.controller;

import com.practice.service.RollbackRuleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rollback")
public class RollbackRuleController {

    private final RollbackRuleService service;

    public RollbackRuleController(RollbackRuleService service) {
        this.service = service;
    }

    @GetMapping("/default-runtime")
    public ResponseEntity<?> case1() {
        service.defaultRuntimeRollback();
        return ResponseEntity.ok("Done Case 1");
    }

    @GetMapping("/default-checked")
    public ResponseEntity<?> case2() throws Exception {
        service.defaultCheckedNoRollback();
        return ResponseEntity.ok("Done Case 2");
    }

    @GetMapping("/force-rollback-checked")
    public ResponseEntity<?> case3() throws Exception {
        service.forceRollbackOnChecked();
        return ResponseEntity.ok("Done Case 3");
    }

    @GetMapping("/no-rollback-runtime")
    public ResponseEntity<?> case4() {
        service.preventRollbackOnRuntime();
        return ResponseEntity.ok("Done Case 4");
    }
}
