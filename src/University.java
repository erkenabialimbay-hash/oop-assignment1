public class University {
    private final String name;
    private final Course[] courses;
    private int count;

    public University(String name, int capacity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("University name cannot be empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.name = name.trim();
        this.courses = new Course[capacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return courses.length;
    }

    public boolean add(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (count >= courses.length) {
            return false;
        }
        courses[count++] = course;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[--count] = null;
                return true;
            }
        }
        return false;
    }

    public Course findById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) {
                return courses[i];
            }
        }
        return null;
    }

    public Course findByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().equalsIgnoreCase(title.trim())) {
                return courses[i];
            }
        }
        return null;
    }

    public double averageCredits() {
        if (count == 0) {
            return 0.0;
        }
        int totalCredits = 0;
        for (int i = 0; i < count; i++) {
            totalCredits += courses[i].getCredits();
        }
        return (double) totalCredits / count;
    }

    public Course[] getAvailableCourses() {
        int availableCount = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].hasAvailableSeats()) {
                availableCount++;
            }
        }
        Course[] result = new Course[availableCount];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].hasAvailableSeats()) {
                result[index++] = courses[i];
            }
        }
        return result;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("No courses in " + name + ".");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(courses[i]);
        }
    }
}