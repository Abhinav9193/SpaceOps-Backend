package com.spaceops.dashboard.dto;

public class DashboardSummaryDTO {
    private int launchCount;
    private int asteroidCount;
    private int satelliteCount;

    public DashboardSummaryDTO() {
    }

    public DashboardSummaryDTO(int launchCount, int asteroidCount, int satelliteCount) {
        this.launchCount = launchCount;
        this.asteroidCount = asteroidCount;
        this.satelliteCount = satelliteCount;
    }

    public int getLaunchCount() {
        return launchCount;
    }

    public void setLaunchCount(int launchCount) {
        this.launchCount = launchCount;
    }

    public int getAsteroidCount() {
        return asteroidCount;
    }

    public void setAsteroidCount(int asteroidCount) {
        this.asteroidCount = asteroidCount;
    }

    public int getSatelliteCount() {
        return satelliteCount;
    }

    public void setSatelliteCount(int satelliteCount) {
        this.satelliteCount = satelliteCount;
    }

    public static DashboardSummaryDTOBuilder builder() {
        return new DashboardSummaryDTOBuilder();
    }

    public static class DashboardSummaryDTOBuilder {
        private int launchCount;
        private int asteroidCount;
        private int satelliteCount;

        public DashboardSummaryDTOBuilder launchCount(int launchCount) {
            this.launchCount = launchCount;
            return this;
        }

        public DashboardSummaryDTOBuilder asteroidCount(int asteroidCount) {
            this.asteroidCount = asteroidCount;
            return this;
        }

        public DashboardSummaryDTOBuilder satelliteCount(int satelliteCount) {
            this.satelliteCount = satelliteCount;
            return this;
        }

        public DashboardSummaryDTO build() {
            return new DashboardSummaryDTO(launchCount, asteroidCount, satelliteCount);
        }
    }
}
