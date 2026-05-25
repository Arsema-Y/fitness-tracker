package com.pluralsight;

public class Workout {
    private String exerciseType;
    private String dayOfWeek;
    private int caloriesBurned;

    public Workout(String exerciseType, String dayOfWeek, int caloriesBurned) {
        this.exerciseType = exerciseType;
        this.dayOfWeek = dayOfWeek;
        this.caloriesBurned = caloriesBurned;
    }

    public String getExerciseType() {
        return exerciseType;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    @Override
    public String toString() {
        return "Workout{type='" + exerciseType + "', day='" + dayOfWeek + "', calories=" + caloriesBurned + "}";
    }
}
