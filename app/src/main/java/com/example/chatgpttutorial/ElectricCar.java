package com.example.chatgpttutorial;

class ElectricCar extends Car {

    // Battery level in percent (0..100)
    private int batteryLevel;

    public ElectricCar(String brand, String color, int maxSpeed, int batteryLevel) {
        super(brand, color, maxSpeed);                // call Car's constructor
        this.batteryLevel = clamp(batteryLevel, 0, 100);
    }

    // Charge to 100% (simple demo)
    public void chargeBattery() {
        batteryLevel = 100;
    }

    public int getBatteryLevel() { return batteryLevel; }

    // Override accelerate to consume a bit of battery on each burst
    @Override
    public void accelerate() {
        if (batteryLevel <= 0) {
            // No battery → can’t accelerate
            return;
        }
        super.accelerate();       // do normal Car acceleration
        batteryLevel = Math.max(batteryLevel - 2, 0); // drain a tiny amount
    }

    // Utility to keep values in range
    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(value, max));
    }
}
