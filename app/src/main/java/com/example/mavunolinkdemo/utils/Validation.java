package com.example.mavunolinkdemo.utils;

public class Validation {

    public static String validateVisit(
            String farmId,
            String batchId,
            String cycleWeek,
            String visitDate,
            String harvest,
            String delivered,
            String returned) {

        if (farmId.isEmpty()) {
            return "Farm ID is required.";
        }

        if (batchId.isEmpty()) {
            return "Batch ID is required.";
        }

        if (cycleWeek.isEmpty()) {
            return "Cycle Week is required.";
        }

        int week;

        try {
            week = Integer.parseInt(cycleWeek);
        } catch (NumberFormatException e) {
            return "Cycle Week must be a whole number.";
        }

        if (week < 1 || week > 6) {
            return "Cycle Week must be between 1 and 6.";
        }

        if (visitDate.isEmpty()) {
            return "Visit Date is required.";
        }

        if (harvest.isEmpty()) {
            return "Harvest amount is required.";
        }

        double harvestAmount;

        try {
            harvestAmount = Double.parseDouble(harvest);
        } catch (NumberFormatException e) {
            return "Harvest must be a valid number.";
        }

        if (!Double.isFinite(harvestAmount)) {
            return "Harvest must be a valid number.";
        }

        if (harvestAmount < 0) {
            return "Harvest cannot be negative.";
        }

        if (delivered.isEmpty() || returned.isEmpty()) {
            return "Enter both delivered and returned box counts.";
        }

        int deliveredBoxes;
        int returnedBoxes;

        try {
            deliveredBoxes = Integer.parseInt(delivered);
            returnedBoxes = Integer.parseInt(returned);
        } catch (NumberFormatException e) {
            return "Box counts must be whole numbers.";
        }

        if (deliveredBoxes < 0 || returnedBoxes < 0) {
            return "Box counts cannot be negative.";
        }

        return null;
    }
}