public class University {
    private final Course[] courses;
    private int count;

    public University(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }
        this.courses = new Course[capacity];
        this.count = 0;
    }

    public boolean add(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (count >= courses.length) {
            System.out.println("University is full, cannot add: " + course.getTitle());
            return false;
        }
        courses[count] = course;
        count++;
        return true;
    }

    public Course findById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) {
                return courses[i];
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("No courses in university.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(courses[i]);
        }
    }

    public double averageCredits() {
        if (count == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += courses[i].getCredits();
        }
        return (double) sum / count;
    }

    public int openCoursesCount() {
        int openCount = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].isOpen()) {
                openCount++;
            }
        }
        return openCount;
    }
}