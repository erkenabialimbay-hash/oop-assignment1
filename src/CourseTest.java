public class CourseTest {
    public static void main(String[] args) {
        Course c1 = new Course("Java", 5);
        check("normal credits", c1.getCredits() == 5);

        Course c2 = new Course("SQL");
        check("default credits and open", c2.getCredits() == 5 && c2.isOpen());

        check("close works once", c1.closeEnrollment() && !c1.closeEnrollment());
        c1.reopenEnrollment();
        check("reopen works", c1.isOpen());

        Course minCourse = new Course("Seminar", 1);
        check("boundary 1 credit accepted", minCourse.getCredits() == 1);

        University emptyUni = new University(2);
        check("empty average is 0", emptyUni.averageCredits() == 0.0);

        University fullUni = new University(1);
        fullUni.add(new Course("One", 4));
        check("full university rejects extra add", !fullUni.add(new Course("Two", 4)));

        check("0 credits throws", throwsIllegal(() -> new Course("Zero", 0)));

        check("blank title throws", throwsIllegal(() -> new Course("   ", 3)));
    }

    private static boolean throwsIllegal(Runnable action) {
        try {
            action.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }
    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}