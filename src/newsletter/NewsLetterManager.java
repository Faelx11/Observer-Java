package newsletter;

import java.util.ArrayList;
import java.util.List;

public class NewsLetterManager {
    private List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber s) { subscribers.add(s); }
    public void unsubscribe(Subscriber s) { subscribers.remove(s); }

    public void publish(String topic, String message) {
        for (Subscriber s : subscribers)
            s.update(topic, message);
    }
}