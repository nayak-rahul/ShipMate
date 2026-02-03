package service;

import view.DriverView;

import java.util.List;

public interface DriverService {
    void onboardDriver(String id, String name);
    List<DriverView> getAllDrivers();
}