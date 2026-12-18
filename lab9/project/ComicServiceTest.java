package lab.web.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** Тесты сервиса ComicService с использованием Mockito. */
@ExtendWith(MockitoExtension.class)
public class ComicServiceTest {

    @Mock
    private ComicRepository repository;

    private ComicService service;

    @BeforeEach
    void setUp() {
        service = new ComicService(repository);
    }

    @Test
    void testGetReaderList() {
        List<String> readers = Arrays.asList("Иванов И.И.", "Петров П.П.");
        when(repository.getReaders()).thenReturn(readers);

        List<String> result = service.getReaderList();

        assertEquals(2, result.size());
        assertEquals("Иванов И.И.", result.get(0));
        verify(repository, times(1)).getReaders();
    }

    @Test
    void testGetComicList() {
        List<Comic> comics = Arrays.asList(
            new Comic("Хикман", "Секретные Войны", true),
            new Comic("Кейтс", "Веном", false)
        );
        when(repository.getComicsByReader("Иванов И.И.")).thenReturn(comics);

        List<Comic> result = service.getComicList("Иванов И.И.");

        assertEquals(2, result.size());
        assertFalse(result.get(1).isRead());
        verify(repository).getComicsByReader("Иванов И.И.");
    }

    @Test
    void testGetComicListEmptyReader() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.getComicList("");
        });
        verifyNoInteractions(repository);
    }

    @Test
    void testGetComicListNullReader() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.getComicList(null);
        });
        verifyNoInteractions(repository);
    }

    @Test
    void testAddComic() {
        service.addComic("Петров П.П.", "Бендис", "День М");

        verify(repository).addComic(eq("Петров П.П."), argThat(comic ->
            comic.getAuthor().equals("Бендис") &&
            comic.getTitle().equals("День М") &&
            !comic.isRead()
        ));
    }

    @Test
    void testHasUnreadComicsTrue() {
        when(repository.getUnreadCount("Иванов И.И.")).thenReturn(3);

        assertTrue(service.hasUnreadComics("Иванов И.И."));
    }

    @Test
    void testHasUnreadComicsFalse() {
        when(repository.getUnreadCount("Петров П.П.")).thenReturn(0);

        assertFalse(service.hasUnreadComics("Петров П.П."));
    }

    @Test
    void testGetUnreadCount() {
        when(repository.getUnreadCount("Сидоров С.С.")).thenReturn(5);

        assertEquals(5, service.getUnreadCount("Сидоров С.С."));
        verify(repository).getUnreadCount("Сидоров С.С.");
    }

    @Test
    void testGetComicListRepositoryReturnsEmpty() {
        when(repository.getComicsByReader("Никто")).thenReturn(Collections.emptyList());

        List<Comic> result = service.getComicList("Никто");

        assertTrue(result.isEmpty());
    }
}