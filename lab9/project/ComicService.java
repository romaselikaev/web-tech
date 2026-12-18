package lab.web.service;

import java.util.List;

/** Сервис для работы со списком комиксов читателя. */
public class ComicService {
    private final ComicRepository repository;

    public ComicService(ComicRepository repository) {
        this.repository = repository;
    }

    /** Возвращает список всех читателей. */
    public List<String> getReaderList() {
        return repository.getReaders();
    }

    /** Возвращает список комиксов выбранного читателя. */
    public List<Comic> getComicList(String readerFIO) {
        if (readerFIO == null || readerFIO.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя читателя не может быть пустым");
        }
        return repository.getComicsByReader(readerFIO);
    }

    /** Добавляет новый комикс читателю. */
    public void addComic(String readerFIO, String author, String title) {
        if (readerFIO == null || readerFIO.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя читателя не может быть пустым");
        }
        Comic comic = new Comic(author, title, false);
        repository.addComic(readerFIO, comic);
    }

    /** Возвращает true, если у читателя есть непрочитанные комиксы. */
    public boolean hasUnreadComics(String readerFIO) {
        return repository.getUnreadCount(readerFIO) > 0;
    }

    /** Возвращает количество непрочитанных комиксов читателя. */
    public int getUnreadCount(String readerFIO) {
        return repository.getUnreadCount(readerFIO);
    }
}