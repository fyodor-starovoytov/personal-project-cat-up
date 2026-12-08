import fi.jyu.prg2.starvera.cat_up.model.Notification;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NotificationModelTest {
    @Test
    void createNotification_addsNotificationToList() {
        Notification notification = new Notification("Test", "This notification is solely used for testing the application.", "test");
        assertEquals(1, Notification.notifications.size());
        assertEquals("Test" + " (" + notification.notificationTime.get() + ")" + "\n" + "This notification is solely used for testing the application.", Notification.notifications.get(0).toString());
    }

    @Test
    void createEmptyNotification_addsNoNotificationToList() {
        Notification notification0 = new Notification("", "This notification is solely used for testing the application.", "test");
        Notification notification1 = new Notification("Test", "", "test");
        assertEquals(0, Notification.notifications.size());
    }
}
