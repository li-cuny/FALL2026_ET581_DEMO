import java.util.*;
import java.util.stream.*;

class Ex13_StreamAPI {
    public static void main(String args[]) {

        // =========================
        // 1. BASIC FILTER
        // =========================
        System.out.println("=== FILTER ===");

        List<Integer> nums = Arrays.asList(10, 15, 20, 25, 30);

        List<Integer> evenNums = nums.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());

        System.out.println("Even numbers: " + evenNums);


        // =========================
        // 2. MAP TRANSFORMATION
        // =========================
        System.out.println("\n=== MAP ===");

        List<Integer> squared = nums.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());

        System.out.println("Squared numbers: " + squared);


        // =========================
        // 3. FILTER + MAP
        // =========================
        System.out.println("\n=== FILTER + MAP ===");

        List<Integer> result = nums.stream()
            .filter(n -> n > 15)
            .map(n -> n + 5)
            .collect(Collectors.toList());

        System.out.println("Filtered + modified: " + result);


        // =========================
        // 4. REDUCE (SUM)
        // =========================
        System.out.println("\n=== REDUCE ===");

        int sum = nums.stream()
            .reduce(0, Integer::sum);

        System.out.println("Sum: " + sum);


        // =========================
        // 5. COUNT
        // =========================
        System.out.println("\n=== COUNT ===");

        long count = nums.stream()
            .filter(n -> n > 15)
            .count();

        System.out.println("Count > 15: " + count);


        // =========================
        // 6. SORTED
        // =========================
        System.out.println("\n=== SORTED ===");

        List<Integer> sorted = nums.stream()
            .sorted()
            .collect(Collectors.toList());

        System.out.println("Sorted: " + sorted);


        // =========================
        // 7. DISTINCT
        // =========================
        System.out.println("\n=== DISTINCT ===");

        List<Integer> dup = Arrays.asList(1, 2, 2, 3, 3, 4, 5);

        List<Integer> unique = dup.stream()
            .distinct()
            .collect(Collectors.toList());

        System.out.println("Unique: " + unique);


        // =========================
        // 8. LIMIT & SKIP
        // =========================
        System.out.println("\n=== LIMIT & SKIP ===");

        List<Integer> limited = nums.stream()
            .limit(3)
            .collect(Collectors.toList());

        System.out.println("Limit 3: " + limited);

        List<Integer> skipped = nums.stream()
            .skip(2)
            .collect(Collectors.toList());

        System.out.println("Skip 2: " + skipped);


        // =========================
        // 9. MATCHERS
        // =========================
        System.out.println("\n=== MATCHERS ===");

        boolean any = nums.stream().anyMatch(n -> n > 25);
        boolean all = nums.stream().allMatch(n -> n > 5);
        boolean none = nums.stream().noneMatch(n -> n < 0);

        System.out.println("Any > 25: " + any);
        System.out.println("All > 5: " + all);
        System.out.println("None < 0: " + none);


        // =========================
        // 10. FIND FIRST
        // =========================
        System.out.println("\n=== FIND FIRST ===");

        Optional<Integer> first = nums.stream()
            .filter(n -> n > 15)
            .findFirst();

        System.out.println("First > 15: " + first.orElse(-1));


        // =========================
        // 11. STRING STREAM
        // =========================
        System.out.println("\n=== STRING STREAM ===");

        List<String> names = Arrays.asList("Sam", "Alex", "John", "Steve", "Al");

        List<String> filteredNames = names.stream()
            .filter(n -> n.length() > 3)
            .map(String::toUpperCase)
            .collect(Collectors.toList());

        System.out.println("Filtered names: " + filteredNames);


        // =========================
        // 12. METHOD REFERENCE
        // =========================
        System.out.println("\n=== METHOD REFERENCE ===");

        names.stream()
            .map(String::toLowerCase)
            .forEach(System.out::println);


        // =========================
        // 13. STREAM WITH CUSTOM CLASS (STUDENT)
        // =========================
        System.out.println("\n=== STUDENT STREAM ===");

        List<Student> students = Arrays.asList(
            new Student("Amit", 22),
            new Student("Rahul", 17),
            new Student("Sita", 25),
            new Student("John", 19),
            new Student("Neha", 16)
        );

        // Filter adults (age >= 18)
        List<Student> adults = students.stream()
            .filter(s -> s.age >= 18)
            .collect(Collectors.toList());

        System.out.println("Adults:");
        adults.forEach(s ->
            System.out.println(s.name + " - " + s.age)
        );

        // Get only names of adults
        List<String> adultNames = students.stream()
            .filter(s -> s.age >= 18)
            .map(s -> s.name)
            .collect(Collectors.toList());

        System.out.println("Adult Names: " + adultNames);

        // Find first minor
        Optional<Student> minor = students.stream()
            .filter(s -> s.age < 18)
            .findFirst();

        if (minor.isPresent())System.out.println(minor.get().name);

    }
}