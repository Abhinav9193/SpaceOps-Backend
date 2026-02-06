package com.spaceops.dashboard.model;

import jakarta.persistence.*;

@Entity
@Table(name = "asteroids")
public class Asteroid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double size;
    private Double distance;
    private Boolean danger;

    public Asteroid() {
    }

    public Asteroid(Long id, String name, Double size, Double distance, Boolean danger) {
        this.id = id;
        this.name = name;
        this.size = size;
        this.distance = distance;
        this.danger = danger;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSize() {
        return size;
    }

    public void setSize(Double size) {
        this.size = size;
    }

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public Boolean getDanger() {
        return danger;
    }

    public void setDanger(Boolean danger) {
        this.danger = danger;
    }

    public static AsteroidBuilder builder() {
        return new AsteroidBuilder();
    }

    public static class AsteroidBuilder {
        private Long id;
        private String name;
        private Double size;
        private Double distance;
        private Boolean danger;

        public AsteroidBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public AsteroidBuilder name(String name) {
            this.name = name;
            return this;
        }

        public AsteroidBuilder size(Double size) {
            this.size = size;
            return this;
        }

        public AsteroidBuilder distance(Double distance) {
            this.distance = distance;
            return this;
        }

        public AsteroidBuilder danger(Boolean danger) {
            this.danger = danger;
            return this;
        }

        public Asteroid build() {
            return new Asteroid(id, name, size, distance, danger);
        }
    }
}
