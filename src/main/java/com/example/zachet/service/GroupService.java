package com.example.zachet.service;

import com.example.zachet.model.Groups;
import com.example.zachet.model.GroupRequest;
import com.example.zachet.repository.GroupRepository;
import org.springframework.stereotype.Service;

@Service
public class GroupService {
    private final GroupRepository repository;

    public GroupService(GroupRepository repository) {
        this.repository = repository;
    }

    public void addGroup(GroupRequest req) {
        repository.save(new Groups(0, req.title()));
    }

    public Iterable<Groups> selectGroups() {
        return repository.findAll();
    }

    public void updateGroup(int id, GroupRequest req) {
        repository.update(req.title(), id);
    }

    public void deleteGroup(int id) {
        repository.deleteById(id);
    }
}
