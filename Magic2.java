// with lambda expressions

import java.util.ArrayList;

public class Magic2 {
    public static void main(String[] args) {

        System.out.println("==========================");
        System.out.println("Students Marks Management");
        System.out.println("==========================");

        ArrayList<Integer> marks = new ArrayList<Integer>();

        marks.add(85);
        marks.add(92);
        marks.add(45);
        marks.add(67);
        marks.add(38);
        marks.add(76);
        marks.add(95);
        marks.add(54);
        marks.add(81);
        marks.add(29);

        // 1. Display all student marks
        System.out.println("\nAll Student Marks:");

        marks.forEach(mark -> {
            System.out.println(mark);
        });


        // 2. Find students who passed
        System.out.println("\nPassed Students:");

        marks.forEach(mark -> {
            if (mark >= 40) {
                System.out.println(mark);
            }
        });


        // 3. Find students who failed
        System.out.println("\nFailed Students:");

        marks.forEach(mark -> {
            if (mark < 40) {
                System.out.println(mark);
            }
        });


        // 4. Find students with excellent marks
        System.out.println("\nExcellent Students:");

        marks.forEach(mark -> {
            if (mark >= 80) {
                System.out.println(mark);
            }
        });


        // 5. Find students who scored between 60 and 79
        System.out.println("\nGood Students:");
        
        marks.forEach(mark -> {
            if (mark >= 60 && mark < 80) {
                System.out.println(mark);
            }
        });


        // 6. Calculate total marks
        int[] total = {0};
        marks.forEach(mark -> {
            total[0] += mark;
        });


        // 7. Find the highest mark
        int[] highest = {0};

        marks.forEach(mark -> {
            if (mark > highest[0]) {
                highest[0] = mark;
            }
        });


        // 8. Find the lowest mark
        int[] lowest = {100};

        marks.forEach(mark -> {
            if (mark < lowest[0]) {
                lowest[0] = mark;
            }
        });

        System.out.println("Lowest Mark: " + lowest[0]);


        // 9. Seach for a specific mark
        System.out.println("\nSearching for 95:");

        marks.forEach(mark -> {
            if (mark == 95) {
                System.out.println("95 found!");
            }
        });


        // 10. Add bonus marks
        System.out.println("\nMarks After Adding Bonus:");

        marks.forEach(mark -> {
            System.out.println(mark + 5);
        });


        // 11. Display marks above average
        double average = (double) total[0] / marks.size();

        System.out.println("\nAverage Marks: " + average);
        System.out.println("Students Above Average: ");

        marks.forEach(mark -> {
            if (mark > average) {
                System.out.println(mark);
            }
        });
    }
}
