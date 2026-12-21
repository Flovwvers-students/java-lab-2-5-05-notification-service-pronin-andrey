public final class EmailChannel extends ConsoleChannel {
    public static final String TYPE = "email";

    @Override
    public String getType() {
        return TYPE;
    }

    @Override
    protected String getContact(User user) {
        return user.getEmail();
    }
}
