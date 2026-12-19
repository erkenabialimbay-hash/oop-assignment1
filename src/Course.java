public class Course {
    private static int nextId = 1;

    private final int id;
    private String title;
    private int credits;
    private int maxStudents;
    private int enrolledStudents;
    private boolean active;

    public Course(String title, int credits, int maxStudents) {
        this.id = nextId++;
        setTitle(title);
        setCredits(credits);
        setMaxStudents(maxStudents);
        this.enrolledStudents = 0;
        this.active = true;
    }

    public Course(String title) {
        this(title, 5, 30);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public boolean isActive() {
        return active;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Course title cannot be empty");
        }
        this.title = title.trim();
    }

    public void setCredits(int credits) {
        if (credits <= 0 || credits > 15) {
            throw new IllegalArgumentException("Credits must be between 1 and 15");
        }
        this.credits = credits;
    }

    public void setMaxStudents(int maxStudents) {
        if (maxStudents <= 0) {
            throw new IllegalArgumentException("Max students must be positive");
        }
        if (maxStudents < this.enrolledStudents) {
            throw new IllegalArgumentException("Max students cannot be less than currently enrolled students");
        }
        this.maxStudents = maxStudents;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean enrollStudent() {
        if (!active || enrolledStudents >= maxStudents) {
            return false;
        }
        enrolledStudents++;
        return true;
    }

    public boolean dropStudent() {
        if (enrolledStudents <= 0) {
            return false;
        }
        enrolledStudents--;
        return true;
    }

    public boolean hasAvailableSeats() {
        return active && enrolledStudents < maxStudents;
    }

    @Override
    public String toString() {
        return "Course{id=" + id +
                ", title='" + title + '\'' +
                ", credits=" + credits +
                ", enrolled=" + enrolledStudents + "/" + maxStudents +
                ", active=" + active + '}';
    }
}