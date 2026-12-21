import java.util.Set;

public final class Subscriber extends User {
    private final Set<String> enabledChannels;

    public Subscriber(int id, String name, String email, String phoneNumber, String pushToken,
            Set<String> enabledChannels) {
        super(id, name, email, phoneNumber, pushToken);
        this.enabledChannels = Set.copyOf(enabledChannels);
    }

    @Override
    public boolean isNotificationEnabled(String channelType) {
        return enabledChannels.contains(channelType);
    }
}
