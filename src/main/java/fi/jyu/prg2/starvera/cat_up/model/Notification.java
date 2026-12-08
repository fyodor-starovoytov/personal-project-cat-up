package fi.jyu.prg2.starvera.cat_up.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Notification {
    private SimpleStringProperty notificationName;
    private SimpleStringProperty notificationDescription;
    public SimpleStringProperty notificationTime;
    private String processName;

    public static final ObservableList<Notification> notifications = FXCollections.observableArrayList();
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public Notification(String notificationName, String notificationDescription, String processName) {

        if (notificationName == null || notificationName.isEmpty()
                || notificationDescription == null || notificationDescription.isEmpty()) return;

        this.notificationName = new SimpleStringProperty(notificationName);
        this.notificationTime = new SimpleStringProperty(LocalDateTime.now().format(FORMATTER));
        this.notificationDescription = new SimpleStringProperty(notificationDescription);
        this.processName = processName.toLowerCase();

        notifications.add(this);
    }

    @Override
    public String toString() {
        return notificationName.get() + " (" + notificationTime.get() + ")" + "\n" + notificationDescription.get();
    }
}
