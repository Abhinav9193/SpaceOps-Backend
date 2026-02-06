package com.spaceops.dashboard.model;

import jakarta.persistence.*;

@Entity
@Table(name = "satellites")
public class Satellite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(columnDefinition = "TEXT")
    private String orbitData;

    public Satellite() {
    }

    public Satellite(Long id, String name, String orbitData) {
        this.id = id;
        this.name = name;
        this.orbitData = orbitData;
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

    public String getOrbitData() {
        return orbitData;
    }

    public void setOrbitData(String orbitData) {
        this.orbitData = orbitData;
    }

    public static SatelliteBuilder builder() {
        return new SatelliteBuilder();
    }

    public static class SatelliteBuilder {
        private Long id;
        private String name;
        private String orbitData;

        public SatelliteBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public SatelliteBuilder name(String name) {
            this.name = name;
            return this;
        }

        public SatelliteBuilder orbitData(String orbitData) {
            this.orbitData = orbitData;
            return this;
        }

        public Satellite build() {
            return new Satellite(id, name, orbitData);
        }
    }
}
