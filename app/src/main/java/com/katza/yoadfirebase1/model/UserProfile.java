package com.katza.yoadfirebase1.model;

public class UserProfile {
    private String uid;
    private int age;
    private double height;
    private double currentWeight;
    private double targetWeight;
    private int currentDailyCalories;
    private int weeksToGoal;
    private int workoutsPerWeek;

    // יעדים שה-AI ימלא מתוך ה-JSON
    private int targetCalories;
    private int targetProtein;
    private int targetCarbs;
    private int targetFat;

    // חובה עבור Firebase Firestore!
    public UserProfile() {}

    public UserProfile(String uid, int age, double height, double currentWeight,
                       double targetWeight, int currentDailyCalories, int weeksToGoal, int workoutsPerWeek) {
        this.uid = uid;
        this.age = age;
        this.height = height;
        this.currentWeight = currentWeight;
        this.targetWeight = targetWeight;
        this.currentDailyCalories = currentDailyCalories;
        this.weeksToGoal = weeksToGoal;
        this.workoutsPerWeek = workoutsPerWeek;
    }

    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }
    public double getCurrentWeight() { return currentWeight; }
    public void setCurrentWeight(double currentWeight) { this.currentWeight = currentWeight; }
    public double getTargetWeight() { return targetWeight; }
    public void setTargetWeight(double targetWeight) { this.targetWeight = targetWeight; }
    public int getCurrentDailyCalories() { return currentDailyCalories; }
    public void setCurrentDailyCalories(int currentDailyCalories) { this.currentDailyCalories = currentDailyCalories; }
    public int getWeeksToGoal() { return weeksToGoal; }
    public void setWeeksToGoal(int weeksToGoal) { this.weeksToGoal = weeksToGoal; }
    public int getWorkoutsPerWeek() { return workoutsPerWeek; }
    public void setWorkoutsPerWeek(int workoutsPerWeek) { this.workoutsPerWeek = workoutsPerWeek; }
    public int getTargetCalories() { return targetCalories; }
    public void setTargetCalories(int targetCalories) { this.targetCalories = targetCalories; }
    public int getTargetProtein() { return targetProtein; }
    public void setTargetProtein(int targetProtein) { this.targetProtein = targetProtein; }
    public int getTargetCarbs() { return targetCarbs; }
    public void setTargetCarbs(int targetCarbs) { this.targetCarbs = targetCarbs; }
    public int getTargetFat() { return targetFat; }
    public void setTargetFat(int targetFat) { this.targetFat = targetFat; }
}
