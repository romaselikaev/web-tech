package lab.web.client;
import java.util.List;
import com.google.gwt.user.client.rpc.RemoteService;
import com.google.gwt.user.client.rpc.RemoteServiceRelativePath;
import lab.web.shared.Comic;
/**
 * Интерфейс удалённого web-сервиса GWT-RPC.
 * Предоставляет методы получения списка читателей и списка комиксов выбранного читателя.
 */
@RemoteServiceRelativePath("comicService")
public interface ComicService extends RemoteService {
    List<String> getReaderList();
    List<Comic> getComicList(String readerFIO) throws IllegalArgumentException;
}