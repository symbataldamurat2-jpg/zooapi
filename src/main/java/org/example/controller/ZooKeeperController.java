package org.example.controller;

import org.example.DB;
import org.example.model.ZooKeeper;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/zookeepers")
public class ZooKeeperController {
    private final DB db = new DB();

    @GetMapping
    public ResponseEntity<List<ZooKeeper>> getAllZooKeepers() {
        try {
            return ResponseEntity.ok(db.getAllZooKeepers());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addZooKeeper(@RequestBody ZooKeeperRequest request) {
        try {
            if (request.name == null || request.employeeId <= 0) {
                return ResponseEntity.badRequest().body("Invalid data");
            }

            ZooKeeper keeper = new ZooKeeper(request.name, request.employeeId);
            db.insertZooKeeper(keeper);
            return ResponseEntity.status(HttpStatus.CREATED).body(keeper);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    static class ZooKeeperRequest {
        public String name;
        public int employeeId;
    }
}