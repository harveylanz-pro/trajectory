package com.lanznavarro.trajectory.service;

import com.lanznavarro.trajectory.model.Status;
import com.lanznavarro.trajectory.repository.StatusRepository;
import org.springframework.stereotype.Service;

@Service
public class StatusService {
    private final StatusRepository statusRepository;

    public StatusService(StatusRepository statusRepository) {
        this.statusRepository = statusRepository;
    }

    public Status saveStatus(String name) {
        Status status = new Status(name);
        return statusRepository.save(status);
    }
}
