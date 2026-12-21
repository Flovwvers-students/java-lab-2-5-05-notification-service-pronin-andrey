public final class CountingNotification extends Notification {
    private static final String TITLE = "Проверка";

    private int callCount;

    public CountingNotification() {
        super(TITLE);
    }

    public int getCallCount() {
        return callCount;
    }

    @Override
    protected String formatBody() {
        callCount++;
        return "Тест";
    }
}
