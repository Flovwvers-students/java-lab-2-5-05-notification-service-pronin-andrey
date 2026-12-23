public abstract class User {
    private final int id;
    private final String name;
    private final String email;
    private final String phoneNumber;
    private final String pushToken;

    protected User(int id, String name, String email, String phoneNumber, String pushToken) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.pushToken = pushToken;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getPushToken() {
        return pushToken;
    }

    public abstract boolean isNotificationEnabled(String channelType);
}
