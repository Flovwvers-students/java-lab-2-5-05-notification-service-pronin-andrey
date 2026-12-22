public final class SmsChannel extends ConsoleChannel {
    public static final String TYPE = "sms";

    @Override
    public String id() {
        return TYPE;
    }

    @Override
    protected String getContact(User user) {
        return user.getPhoneNumber();
    }
}
