public final class ClassroomChangeNotification extends Notification {
    private static final String TITLE = "Расписание";

    private final int classroom;

    public ClassroomChangeNotification(int classroom) {
        super(TITLE);
        this.classroom = classroom;
    }

    @Override
    protected String formatBody() {
        return "Пара перенесена в аудиторию " + classroom;
    }
}
