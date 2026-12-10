package notification;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;

public final class DeadlineReminderNotification extends Notification {
    private static final DateTimeFormatter RUSSIAN_DATE =
            DateTimeFormatter.ofPattern("d MMMM", Locale.forLanguageTag("ru"));

    private final String assignment;
    private final LocalDate dueDate;

    public DeadlineReminderNotification(String title, String assignment, LocalDate dueDate) {
        super(title);
        this.assignment = Objects.requireNonNull(assignment, "assignment");
        this.dueDate = Objects.requireNonNull(dueDate, "dueDate");
    }

    @Override
    protected String formatBody() {
        return "Срок сдачи работы „" + assignment + "“ — " + dueDate.format(RUSSIAN_DATE);
    }
}
