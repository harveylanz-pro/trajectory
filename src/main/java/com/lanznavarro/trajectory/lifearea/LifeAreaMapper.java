package com.lanznavarro.trajectory.lifearea;

import com.lanznavarro.trajectory.lifearea.dto.CreateLifeAreaRequest;
import com.lanznavarro.trajectory.lifearea.dto.LifeAreaResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LifeAreaMapper {

    public static LifeAreaResponse toResponse(LifeArea lifeArea) {
        return new LifeAreaResponse(lifeArea.getId(), lifeArea.getName(), lifeArea.getDescription());
    }

    public static List<LifeAreaResponse> toResponseList(List<LifeArea> lifeAreaList) {
        List<LifeAreaResponse> lifeAreaResponseList = new ArrayList<>();
        for (LifeArea lifeArea : lifeAreaList) {
            lifeAreaResponseList.add(toResponse(lifeArea));
        }
        return lifeAreaResponseList;
    }

    public static LifeArea createToEntity(CreateLifeAreaRequest req) {
        return new LifeArea(req.name(), req.description());
    }

}
