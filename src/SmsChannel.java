public final class SmsChannel extends ConsoleChannel {
    public static final String TYPE = "sms";

    @Override
    public String getType() {
        return TYPE;
    }

    @Override
    protected String getContact(User user) {
        return user.getPhoneNumber();
    }
}
