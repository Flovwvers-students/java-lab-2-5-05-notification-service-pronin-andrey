public final class PushChannel extends ConsoleChannel {
    public static final String TYPE = "push";

    @Override
    public String getType() {
        return TYPE;
    }

    @Override
    protected String getContact(User user) {
        return user.getPushToken();
    }
}
