package Day05;

import java.util.*;
import java.util.stream.Stream;

public class StreamsAndLambda {
    static class Student {
        int roll;
        int marks;
        String name;

        Student(int r, String n, int m) {
            roll = r;
            name = n;
            marks = m;
        }

        int getRoll() {
            return roll;
        }

        String getName() {
            return name;
        }

        int getMarks() {
            return marks;
        }
    }

    public static void main(String[] args) {
        // Streams and Lambda expressions will be covered here
        int arr[] = { 1, 2, 3, 4, 5 };
        int max = Arrays.stream(arr).max().getAsInt(); // without getAsInt() method, it will say cannot convert from
                                                       // OptionalInt to int
        System.out.println("Maximum value: " + max);

        int d = 40; // Primitive int has no toString() method.
        Stream.iterate(1, n -> n + 1)
                // Convert d with Integer.toString(d) or String.valueOf(d).
                .filter(x -> x.toString().contains(Integer.toString(d)))
                .limit(10)
                // forEach() consumes values; println() returns void, so map() is wrong.
                .forEach(System.out::println);

        Student[] students = {
                new Student(110, "abc", 70),
                new Student(101, "bcd", 80),
                new Student(120, "xyz", 60)
        };
    }
}
