public final class DeadlineReminderNotification extends Notification {
    private static final String TITLE = "Напоминание";

    private final String assignment;
    private final String deadline;

    public DeadlineReminderNotification(String assignment, String deadline) {
        super(TITLE);
        this.assignment = assignment;
        this.deadline = deadline;
    }

    @Override
    protected String formatBody() {
        return "Срок сдачи работы „" + assignment + "“ — " + deadline;
    }
}
