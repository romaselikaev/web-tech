package lab.web.server;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.google.gwt.user.server.rpc.RemoteServiceServlet;
import lab.web.client.ComicService;
import lab.web.shared.Comic;
/**
 * Серверная реализация удалённого сервиса ComicService.
 * Хранит список комиксов в памяти и выдаёт его по запросу клиента.
 */
@SuppressWarnings("serial")
public class ComicServiceImpl extends RemoteServiceServlet implements ComicService {
    private Map<String, List<Comic>> db = null;

    public List<String> getReaderList() {
        if (db == null) initDB();
        String[] tmp = new String[db.keySet().size()];
        db.keySet().toArray(tmp);
        return Arrays.asList(tmp);
    }

    public List<Comic> getComicList(String readerFIO) throws IllegalArgumentException {
        if (db == null) initDB();
        if (db.containsKey(readerFIO)) return db.get(readerFIO);
        throw new IllegalArgumentException("Нет читателя " + readerFIO);
    }

    private void initDB() {
        db = new HashMap<String, List<Comic>>();
        List<Comic> e1 = new ArrayList<Comic>();
        e1.add(new Comic("Джонатан Хикман", "Секретные Войны", true));
        e1.add(new Comic("Брайан Бендис", "День М", true));
        e1.add(new Comic("Донни Кейтс", "Веном", false));
        db.put("Иванов И.И.", e1);

        List<Comic> e2 = new ArrayList<Comic>();
        e2.add(new Comic("Донни Кейтс", "Веном", true));
        db.put("Петров П.П.", e2);
    }
}