public final class EmailChannel extends ConsoleChannel {
    public static final String TYPE = "email";

    @Override
    public String id() {
        return TYPE;
    }

    @Override
    protected String getContact(User user) {
        return user.getEmail();
    }
}
