package com.lanznavarro.trajectory.lifearea;

import org.springframework.stereotype.Service;

import java.util.List;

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

    public List<LifeArea> findAll() {
        return lifeAreaRepo.findAll();
    }

    public LifeArea findById(Long id) {
        return lifeAreaRepo.findById(id).orElse(null);
    }

}
