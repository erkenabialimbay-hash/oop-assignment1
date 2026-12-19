public class CourseTest {
    public static void main(String[] args) {
        // --- Normal cases ---
        Course c1 = new Course("Java", 5, 25);
        check("normal: title and credits saved", c1.getTitle().equals("Java") && c1.getCredits() == 5);
        check("normal: unique auto-generated ID", c1.getId() > 0);

        c1.enrollStudent();
        check("normal: enroll increments count", c1.getEnrolledStudents() == 1);

        University uni = new University("AITU", 2);
        uni.add(c1);
        check("normal: findById returns added course", uni.findById(c1.getId()) == c1);

        // --- Boundary cases ---
        Course minCourse = new Course("Mini", 1, 1);
        check("boundary: 1 credit and 1 max student accepted", minCourse.getCredits() == 1 && minCourse.getMaxStudents() == 1);
        minCourse.enrollStudent();
        check("boundary: enrolling when full returns false", !minCourse.enrollStudent());

        University emptyUni = new University("EmptyUni", 1);
        check("boundary: averageCredits on empty university is 0.0", emptyUni.averageCredits() == 0.0);

        uni.add(minCourse);
        check("boundary: adding to full university returns false", !uni.add(new Course("Extra")));

        // --- Invalid cases ---
        try {
            new Course("", 5, 10);
            check("invalid: empty title rejected", false);
        } catch (IllegalArgumentException e) {
            check("invalid: empty title rejected", true);
        }

        try {
            new Course("BadCredits", 0, 10);
            check("invalid: 0 credits rejected", false);
        } catch (IllegalArgumentException e) {
            check("invalid: 0 credits rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}