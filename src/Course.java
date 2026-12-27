public class Course {
    private static int nextId = 1;

    private final int id;
    private String title;
    private int credits;
    private boolean open;

    public Course(String title, int credits) {
        this.id = nextId++;
        setTitle(title);
        setCredits(credits);
        this.open = true;
    }
    public Course(String title) {
        this(title, 5);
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
    public boolean isOpen() {
        return open;
    }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Course title cannot be empty");
        }
        this.title = title.trim();
    }

    public void setCredits(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException("Credits must be > 0");
        }
        this.credits = credits;
    }
    public boolean closeEnrollment() {
        if (!open) {
            return false;
        }
        open = false;
        return true;
    }
    public void reopenEnrollment() {
        open = true;
    }
    public boolean isHeavyCourse() {
        return credits >= 6;
    }
    @Override
    public String toString() {
        return "Course{id=" + id + ", title='" + title + "', credits=" + credits + ", open=" + open + "}";
    }
}