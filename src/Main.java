public class Main {
    public static void main(String[] args) {
        University uni = new University(3);

        Course c1 = new Course("OOP Java", 6);
        Course c2 = new Course("Databases"); // по умолчанию 5 кредитов
        Course c3 = new Course("Algorithms", 6);

        uni.add(c1);
        uni.add(c2);
        uni.add(c3);

        // Проверка переполнения
        uni.add(new Course("Extra Course", 4));

        System.out.println("All courses:");
        uni.printAll();

        System.out.println("Average credits: " + uni.averageCredits());
        System.out.println("Open courses: " + uni.openCoursesCount());

        System.out.println("Close c1: " + c1.closeEnrollment());
        System.out.println("Is c1 heavy? " + c1.isHeavyCourse());
        System.out.println("Open courses after close: " + uni.openCoursesCount());

        System.out.println("Find c2: " + uni.findById(c2.getId()));
        System.out.println("Remove c2: " + uni.removeById(c2.getId()));

        System.out.println("Courses after removal:");
        uni.printAll();

        try {
            new Course("Broken Course", -2);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}