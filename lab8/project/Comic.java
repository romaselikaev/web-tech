package lab.web.shared;
import java.io.Serializable;
/**
 * Общий сериализуемый класс для передачи данных о комиксе между клиентом и сервером
 * через механизм GWT-RPC. Реализует Serializable.
 */
public class Comic implements Serializable {
    private static final long serialVersionUID = 1L;
    private String author;
    private String title;
    private boolean read;

    public Comic() {}
    public Comic(String author, String title, boolean read) {
        this.author = author; this.title = title; this.read = read;
    }
    public String getAuthor() { return author; }
    public String getTitle() { return title; }
    public boolean isRead() { return read; }
}