package newsletter;

import java.util.Set;

public class UserSubscriber implements Subscriber {
    private String name;
    private Set<String> topics;

    public UserSubscriber(String name, Set<String> topics) {
        this.name = name;
        this.topics = topics;
    }

    @Override
    public void update(String topic, String message) {
        if (topics.contains(topic)) {
            System.out.println(name + " recebeu [" + topic + "]: " + message);
        }
    }
}