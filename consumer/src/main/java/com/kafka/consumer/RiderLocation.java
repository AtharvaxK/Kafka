package com.kafka.consumer;

public class RiderLocation {
    private String riderId;
    private double latitude;
    private double longitude;

    public RiderLocation(String riderId, double longitude, double latitude) {
        this.riderId = riderId;
        this.longitude = longitude;
        this.latitude = latitude;
    }

    public RiderLocation() {
    }

    public String getRiderId() {
        return riderId;
    }



    public void setRiderId(String riderId) {
        this.riderId = riderId;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    @Override
    public String toString() {
        return "RiderLocation{" +
                "riderId='" + riderId + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}
