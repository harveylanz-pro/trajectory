package com.lanznavarro.trajectory.service;

import com.lanznavarro.trajectory.model.LifeArea;
import com.lanznavarro.trajectory.repository.LifeAreaRepository;
import org.springframework.stereotype.Service;

@Service
public class LifeAreaService {
    private final LifeAreaRepository lifeAreaRepo;

    public LifeAreaService(LifeAreaRepository lifeAreaRepo) {
        this.lifeAreaRepo = lifeAreaRepo;
    }

    public LifeArea saveLifeArea(String name, String description) {
        LifeArea lifeArea = new LifeArea(name, description);
        return lifeAreaRepo.save(lifeArea);
    }
}
