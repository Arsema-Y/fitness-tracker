package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Workout> log = getWorkoutLog();

        // 1. Filter by exercise type
        String searchType = "Running";
        System.out.println("--- " + searchType + " Sessions ---");
        List<Workout> runningWorkouts = getWorkoutsByType(log, searchType);
        printWorkouts(runningWorkouts);

        // 2. Sum the total calories burned across all workouts
        int totalCalories = getTotalCaloriesBurned(log);
        System.out.println("\nTotal Calories Burned: " + totalCalories);

        // 3. Count how many times a specific exercise was performed
        String countType = "Yoga";
        long yogaCount = countWorkoutsByType(log, countType);
        System.out.println("Number of " + countType + " sessions: " + yogaCount);

        // 4. Map to get just the calorie values
        List<Integer> caloriesList = getCalorieCounts(log);

        // 5. Display the highest and lowest calorie burns using Collections min/max
        if (!caloriesList.isEmpty()) {
            int highestBurn = Collections.max(caloriesList);
            int lowestBurn = Collections.min(caloriesList);
            System.out.println("\nHighest Calorie Burn: " + highestBurn);
            System.out.println("Lowest Calorie Burn: " + lowestBurn);
        }
    }

    /**
     * TASK 1: Filter workouts by their exercise type.
     */
    private static List<Workout> getWorkoutsByType(List<Workout> workouts, String exerciseType) {
        // STEP A (Traditional Loop):
        // Think about how you would do this with a standard for-each loop.
        // You would create a new empty List<Workout>, loop through 'workouts',
        // use an if-statement to check if w.getExerciseType().equalsIgnoreCase(exerciseType),
        // add matching items to your list, and return it.

        // STEP B (Streams):
        // Comment out your loop if you wrote one, and implement it using Streams.
        // 1. Open a stream: workouts.stream()
        // 2. Use .filter() to keep only workouts that match the input exerciseType.
        // 3. Use .toList() to collect the results into a list and return it.

        List<Workout> workoutsByType =
                workouts.stream()
                        .filter(i -> i.getExerciseType().equals(exerciseType))
                        .toList();

        workoutsByType.forEach(System.out::println);

        return workoutsByType; // Replace this line
    }

    /**
     * TASK 2: Calculate the total sum of all calories burned.
     */
    private static int getTotalCaloriesBurned(List<Workout> workouts) {
        // STEP A (Traditional Loop):
        // Think about how you would do this with a standard loop.
        // You would declare an int total = 0;, loop through all workouts,
        // add each workout's caloriesBurned to the total, and return the total.

        // STEP B (Streams):
        // Convert the logic to a Stream pipeline.
        // 1. Open a stream: workouts.stream()
        // 2. Map the workouts to their calorie values using .mapToInt(Workout::getCaloriesBurned)
        // 3. Chain the .sum() terminal operation to total them up and return it.

        int totalCaloriesBurned =
                workouts.stream()
                        .mapToInt(Workout::getCaloriesBurned)
                        .sum();
       //  System.out.println("Total Calories Burned: " + totalCaloriesBurned);
        return totalCaloriesBurned; // Replace this line
    }

    /**
     * TASK 3: Count how many workouts match a given type.
     */
    private static long countWorkoutsByType(List<Workout> workouts, String exerciseType) {
        // STEP A (Traditional Loop):
        // Think about how you would do this with a loop.
        // You would declare an int count = 0;, loop through the workouts,
        // increment count if the exerciseType matches, and return it.

        // STEP B (Streams):
        // Convert the logic to a Stream pipeline.
        // 1. Open a stream: workouts.stream()
        // 2. Filter out workouts that don't match the exercise type.
        // 3. Use the .count() terminal operation to return the total count as a long.

        return workouts.stream()
                .filter(i -> i.getExerciseType().equals(exerciseType))
                .count();
    }

    /**
     * TASK 4: Transform a list of Workouts into a list of just their calorie counts (Integers).
     */
    private static List<Integer> getCalorieCounts(List<Workout> workouts) {
        // STEP A (Traditional Loop):
        // You would create a List<Integer> calories = new ArrayList<>();
        // Loop through 'workouts', get each calorie value, add it to the list, and return it.

        // STEP B (Streams):
        // 1. Open a stream: workouts.stream()
        // 2. Use .map() to transform each Workout object into its calorie value (Workout::getCaloriesBurned).
        // 3. Use .toList() to collect the integers into a list and return it.

        return workouts.stream()
                .map(Workout::getCaloriesBurned)
                .toList();
    }

    /**
     * TASK 5: Print out each workout in the list.
     */
    private static void printWorkouts(List<Workout> workouts) {
        // STEP A (Traditional Loop):
        // You would write a for-each loop and call System.out.println(workout);

        // STEP B (Streams):
        // Use a stream pipeline and the .forEach() terminal operation
        // combined with a method reference (System.out::println) to print them all.

        workouts.stream()
                .forEach(System.out::println);

    }

    // Helper method to populate our test fitness tracker data
    private static List<Workout> getWorkoutLog() {
        List<Workout> log = new ArrayList<>();
        log.add(new Workout("Running", "Monday", 450));
        log.add(new Workout("Yoga", "Tuesday", 180));
        log.add(new Workout("Weightlifting", "Wednesday", 320));
        log.add(new Workout("Running", "Thursday", 500));
        log.add(new Workout("Cycling", "Friday", 600));
        log.add(new Workout("Yoga", "Saturday", 200));
        log.add(new Workout("Weightlifting", "Sunday", 310));
        log.add(new Workout("Running", "Monday", 420));
        log.add(new Workout("Swimming", "Tuesday", 550));
        return log;
    }
}