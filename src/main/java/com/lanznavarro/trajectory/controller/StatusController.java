package com.lanznavarro.trajectory.controller;

import com.lanznavarro.trajectory.model.Status;
import com.lanznavarro.trajectory.model.StatusDTO;
import com.lanznavarro.trajectory.service.StatusService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/status")
public class StatusController {

    private final StatusService statusService;

    public StatusController(StatusService statusService) {
        this.statusService = statusService;
    }

    @GetMapping("/getStatus")
    public String getStatus() {
        return "Project Trajectory running";
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Status saveStatus(@RequestBody StatusDTO req) {
        return statusService.saveStatus(req.name());
    }

}
