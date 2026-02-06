package com.spaceops.dashboard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "launches")
public class Launch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String provider;
    private LocalDateTime date;
    private String status;

    public Launch() {
    }

    public Launch(Long id, String name, String provider, LocalDateTime date, String status) {
        this.id = id;
        this.name = name;
        this.provider = provider;
        this.date = date;
        this.status = status;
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

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public static LaunchBuilder builder() {
        return new LaunchBuilder();
    }

    public static class LaunchBuilder {
        private Long id;
        private String name;
        private String provider;
        private LocalDateTime date;
        private String status;

        public LaunchBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public LaunchBuilder name(String name) {
            this.name = name;
            return this;
        }

        public LaunchBuilder provider(String provider) {
            this.provider = provider;
            return this;
        }

        public LaunchBuilder date(LocalDateTime date) {
            this.date = date;
            return this;
        }

        public LaunchBuilder status(String status) {
            this.status = status;
            return this;
        }

        public Launch build() {
            return new Launch(id, name, provider, date, status);
        }
    }
}
