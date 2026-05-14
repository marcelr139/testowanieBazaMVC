package app;

public class Task {
    public int id;
    public String title;
    public String description;
    public boolean isDone;

    public Task(int id, String title, String description, boolean isDone) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isDone = isDone;
    }
    public boolean czyTytulJestPoprawny() {
        if (title == null) return false;
        return title.trim().length() >= 3;
    }
}
