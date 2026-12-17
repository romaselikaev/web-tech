package lab.web.client;

import java.util.List;
import com.google.gwt.user.client.rpc.AsyncCallback;
import lab.web.shared.Comic;

/** Асинхронный интерфейс для обращения к сервису без блокировки UI. */
public interface ComicServiceAsync {
    void getReaderList(AsyncCallback<List<String>> callback);
    void getComicList(String readerFIO, AsyncCallback<List<Comic>> callback);
}