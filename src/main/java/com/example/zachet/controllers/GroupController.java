package com.example.zachet.controllers;

import com.example.zachet.model.Groups;
import com.example.zachet.model.GroupRequest;
import com.example.zachet.service.GroupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class GroupController {
    private final GroupService service;

    public GroupController(GroupService service) {
        this.service = service;
    }

    @GetMapping("/group")
    public ResponseEntity<Iterable<Groups>> getGroup() {
        return ResponseEntity.ok(service.selectGroups());
    }

    @PostMapping("/group")
    public ResponseEntity<Void> postGroup(@RequestBody GroupRequest req) {
        service.addGroup(req);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/group/update/{id}")
    public ResponseEntity<Void> updateGroup(@PathVariable int id,
                                             @RequestBody GroupRequest req) {
        service.updateGroup(id, req);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/group/delete/{id}")
    public ResponseEntity<Void> deleteGroup(@PathVariable int id) {
        service.deleteGroup(id);
        return ResponseEntity.ok().build();
    }
}
