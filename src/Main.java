public class Main {
    public static void main(String[] args) {
        University university = new University("Astana IT University", 4);

        Course java = new Course("Object-Oriented Programming", 5, 2);
        Course calculus = new Course("Calculus I");
        Course algorithms = new Course("Algorithms and Data Structures", 6, 30);

        university.add(java);
        university.add(calculus);
        university.add(algorithms);

        System.out.println("=== All courses ===");
        university.printAll();

        System.out.println("\n=== Enrolling students in OOP ===");
        System.out.println("Enroll 1: " + java.enrollStudent());
        System.out.println("Enroll 2: " + java.enrollStudent());
        System.out.println("Enroll 3 (full): " + java.enrollStudent());
        System.out.println("Has seats: " + java.hasAvailableSeats());
        System.out.println("Drop 1: " + java.dropStudent());
        System.out.println("Has seats after drop: " + java.hasAvailableSeats());

        System.out.println("\n=== Statistics & Filter ===");
        System.out.printf("Average credits: %.2f%n", university.averageCredits());
        System.out.println("Available courses:");
        for (Course c : university.getAvailableCourses()) {
            System.out.println("  " + c);
        }

        System.out.println("\n=== Search & Remove ===");
        System.out.println("Find 'Calculus I': " + university.findByTitle("Calculus I"));
        System.out.println("Remove ID " + calculus.getId() + ": " + university.removeById(calculus.getId()));
        System.out.println("Courses after removal:");
        university.printAll();

        System.out.println("\n=== Validation Demo ===");
        try {
            new Course("Invalid Course", -3, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}