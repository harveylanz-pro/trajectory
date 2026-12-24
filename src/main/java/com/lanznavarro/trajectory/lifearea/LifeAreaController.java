package com.lanznavarro.trajectory.lifearea;

import com.lanznavarro.trajectory.lifearea.dto.CreateLifeAreaRequest;
import com.lanznavarro.trajectory.lifearea.dto.LifeAreaResponse;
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
    public LifeAreaResponse create(@RequestBody CreateLifeAreaRequest lifeAreaDTO) {
        return lifeAreaService.saveLifeArea(lifeAreaDTO);
    }

    @GetMapping("/all")
    public List<LifeAreaResponse> findAll() {
        return lifeAreaService.findAll();
    }

    @GetMapping("/specific/{id}")
    public LifeAreaResponse findSpecific(@PathVariable Long id) {
        return lifeAreaService.findById(id);
    }
}
