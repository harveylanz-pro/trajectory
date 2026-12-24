package com.lanznavarro.trajectory.lifearea;

import jakarta.persistence.*;

@Entity
@Table(name="life_area")
public class LifeArea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    public LifeArea() {}
    public LifeArea(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
}
