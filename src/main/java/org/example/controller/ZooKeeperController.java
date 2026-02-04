package org.example.controller;

import org.example.DB;
import org.example.model.ZooKeeper;  // ← ПРАВИЛЬНО: ZooKeeper с большой Z и K
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/zookeepers")
public class ZooKeeperController {  // ← Тоже с большой Z и K
    private final DB db = new DB();

    @GetMapping
    public ResponseEntity<List<ZooKeeper>> getAllZooKeepers() {  // ← ZooKeeper
        try {
            return ResponseEntity.ok(db.getAllZooKeepers());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addZooKeeper(@RequestBody ZooKeeperRequest request) {  // ← ZooKeeper
        try {
            if (request.name == null || request.employeeId <= 0) {
                return ResponseEntity.badRequest().body("Invalid data");
            }

            ZooKeeper keeper = new ZooKeeper(request.name, request.employeeId);  // ← ZooKeeper
            db.insertZooKeeper(keeper);
            return ResponseEntity.status(HttpStatus.CREATED).body(keeper);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    static class ZooKeeperRequest {  // ← ZooKeeper
        public String name;
        public int employeeId;
    }
}