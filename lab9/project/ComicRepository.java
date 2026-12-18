package lab.web.service;

import java.util.List;

/** Интерфейс хранилища комиксов (имитация базы данных). */
public interface ComicRepository {
    /** Возвращает список всех читателей. */
    List<String> getReaders();
    /** Возвращает список комиксов выбранного читателя. */
    List<Comic> getComicsByReader(String readerFIO);
    /** Добавляет комикс читателю. */
    void addComic(String readerFIO, Comic comic);
    /** Возвращает количество непрочитанных комиксов читателя. */
    int getUnreadCount(String readerFIO);
}