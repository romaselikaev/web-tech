package lab.web.client;
import java.util.List;
import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.core.client.GWT;
import com.google.gwt.event.dom.client.ClickEvent;
import com.google.gwt.event.dom.client.ClickHandler;
import com.google.gwt.user.cellview.client.CellTable;
import com.google.gwt.user.cellview.client.TextColumn;
import com.google.gwt.user.client.rpc.AsyncCallback;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.DialogBox;
import com.google.gwt.user.client.ui.ListBox;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.VerticalPanel;
import com.google.gwt.user.client.ui.Label;
import lab.web.shared.Comic;
/**
 * Точка входа GWT-приложения: отображает список комиксов выбранного читателя.
 * Содержит выпадающий список читателей, кнопку запроса и таблицу результатов в DialogBox.
 */
public class ComicModule implements EntryPoint {
    private final ComicServiceAsync comicService = GWT.create(ComicService.class);
    
    public void onModuleLoad() {
        final ListBox readerListBox = new ListBox(false);
        final Label errorLabel = new Label();
        final Button sendButton = new Button("Получить список комиксов");

        RootPanel.get("readerListBoxContainer").add(readerListBox);
        RootPanel.get("errorLabelContainer").add(errorLabel);
        RootPanel.get("sendButtonContainer").add(sendButton);

        comicService.getReaderList(new AsyncCallback<List<String>>() {
            public void onFailure(Throwable caught) { errorLabel.setText("Ошибка сервера!"); }
            public void onSuccess(List<String> result) {
                for (String r : result) readerListBox.addItem(r);
            }
        });

        final DialogBox dialogBox = new DialogBox();
        dialogBox.setText("Список комиксов");
        dialogBox.setAnimationEnabled(true);
        final Button closeButton = new Button("Закрыть");
        VerticalPanel dialogVPanel = new VerticalPanel();
        final CellTable<Comic> table = createCellTable();
        dialogVPanel.add(table);
        dialogVPanel.setHorizontalAlignment(VerticalPanel.ALIGN_RIGHT);
        dialogVPanel.add(closeButton);
        dialogBox.setWidget(dialogVPanel);

        closeButton.addClickHandler(new ClickHandler() {
            public void onClick(ClickEvent event) { dialogBox.hide(); sendButton.setEnabled(true); }
        });

        sendButton.addClickHandler(new ClickHandler() {
            public void onClick(ClickEvent event) {
                errorLabel.setText("");
                final String reader = readerListBox.getValue(readerListBox.getSelectedIndex());
                sendButton.setEnabled(false);
                comicService.getComicList(reader, new AsyncCallback<List<Comic>>() {
                    public void onFailure(Throwable caught) { dialogBox.setText("Ошибка!"); dialogBox.center(); }
                    public void onSuccess(List<Comic> result) {
                        dialogBox.setText("Комиксы: " + reader);
                        table.setRowCount(result.size(), true);
                        table.setRowData(0, result);
                        dialogBox.center();
                    }
                });
            }
        });
    }

    private CellTable<Comic> createCellTable() {
        CellTable<Comic> table = new CellTable<Comic>();
        TextColumn<Comic> authorCol = new TextColumn<Comic>() { public String getValue(Comic o) { return o.getAuthor(); } };
        table.addColumn(authorCol, "Автор");
        TextColumn<Comic> titleCol = new TextColumn<Comic>() { public String getValue(Comic o) { return o.getTitle(); } };
        table.addColumn(titleCol, "Название");
        TextColumn<Comic> readCol = new TextColumn<Comic>() { public String getValue(Comic o) { return o.isRead() ? "Да" : "Нет"; } };
        table.addColumn(readCol, "Прочитал");
        return table;
    }
}