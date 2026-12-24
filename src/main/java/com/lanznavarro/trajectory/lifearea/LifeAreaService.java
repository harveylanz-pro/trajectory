package com.lanznavarro.trajectory.lifearea;

import com.lanznavarro.trajectory.lifearea.dto.CreateLifeAreaRequest;
import com.lanznavarro.trajectory.lifearea.dto.LifeAreaResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LifeAreaService {
    private final LifeAreaRepository lifeAreaRepo;

    public LifeAreaService(LifeAreaRepository lifeAreaRepo) {
        this.lifeAreaRepo = lifeAreaRepo;
    }

    public LifeAreaResponse saveLifeArea(CreateLifeAreaRequest req) {
        LifeArea lifeArea = LifeAreaMapper.createToEntity(req);
        LifeArea savedLifeArea = lifeAreaRepo.save(lifeArea);
        return LifeAreaMapper.toResponse(savedLifeArea);
    }

    public List<LifeAreaResponse> findAll() {
        List<LifeArea> list = lifeAreaRepo.findAll();
        return list.isEmpty() ? new ArrayList<>() : LifeAreaMapper.toResponseList(list);
    }

    public LifeAreaResponse findById(Long id) {
        LifeArea lifeArea =  lifeAreaRepo.findById(id).orElse(null);
        return lifeArea != null ? LifeAreaMapper.toResponse(lifeArea) : null;
    }

}
