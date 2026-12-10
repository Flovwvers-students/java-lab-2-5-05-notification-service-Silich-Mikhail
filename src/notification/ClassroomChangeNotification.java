package notification;

import java.util.Objects;

public final class ClassroomChangeNotification extends Notification {
    private final String room;

    public ClassroomChangeNotification(String title, String room) {
        super(title);
        this.room = Objects.requireNonNull(room, "room");
    }

    @Override
    protected String formatBody() {
        return "Пара перенесена в аудиторию " + room;
    }
}
