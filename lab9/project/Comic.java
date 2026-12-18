package lab.web.service;

/** Класс, представляющий комикс. */
public class Comic {
    private String author;
    private String title;
    private boolean read;

    public Comic() {}

    public Comic(String author, String title, boolean read) {
        this.author = author;
        this.title = title;
        this.read = read;
    }

    public String getAuthor() { return author; }
    public String getTitle() { return title; }
    public boolean isRead() { return read; }

    @Override
    public String toString() {
        return author + " — " + title + (read ? " [прочитано]" : " [не прочитано]");
    }
}