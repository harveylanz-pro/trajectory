package com.lanznavarro.trajectory.controller;

import com.lanznavarro.trajectory.model.LifeArea;
import com.lanznavarro.trajectory.model.LifeAreaDTO;
import com.lanznavarro.trajectory.service.LifeAreaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/life-area")
public class LifeAreaController {

    private final LifeAreaService lifeAreaService;

    public LifeAreaController(LifeAreaService lifeAreaService) {
        this.lifeAreaService = lifeAreaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LifeArea create(@RequestBody LifeAreaDTO lifeAreaDTO) {
        return lifeAreaService.saveLifeArea(lifeAreaDTO.name(), lifeAreaDTO.description());
    }

    @GetMapping("/all")
    public List<LifeArea> findAll() {
        return lifeAreaService.findAll();
    }

    @GetMapping("/specific/{id}")
    public LifeArea findSpecific(@PathVariable Long id) {
        return lifeAreaService.findById(id);
    }


}
