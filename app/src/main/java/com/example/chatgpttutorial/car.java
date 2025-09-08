package com.example.chatgpttutorial;

// Car is our base class (blueprint) for cars in general.
class Car {

    // ===== Encapsulated fields (kept private) =====
    private String brand;     // e.g., "Toyota"
    private String color;     // e.g., "Red"
    private int speed;        // current speed in km/h (or mph if you prefer)
    private final int maxSpeed; // simple cap to avoid runaway values

    // ===== Constructor: initialize a new Car with brand, color, and a speed cap =====
    public Car(String brand, String color, int maxSpeed) {
        this.brand = brand;
        this.color = color;
        this.maxSpeed = Math.max(10, maxSpeed); // safety: ensure maxSpeed is sensible
        this.speed = 0;                         // start stationary
    }

    // ===== Behavior: accelerate / brake =====
    public void accelerate() {
        // Increase speed by 10, but do not exceed maxSpeed
        speed = Math.min(speed + 10, maxSpeed);
    }

    public void brake() {
        // Decrease speed by 10, don’t go below zero
        speed = Math.max(speed - 10, 0);
    }

    // ===== Getters/Setters (controlled access to private fields) =====
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getSpeed() { return speed; }

    public int getMaxSpeed() { return maxSpeed; }
}