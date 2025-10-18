import newsletter.*;
import java.util.Set;

public class Demo {
    public static void main(String[] args) {
        NewsLetterManager manager = new NewsLetterManager();

        manager.subscribe(new UserSubscriber("Rafael", Set.of("Java", "Design")));
        manager.subscribe(new UserSubscriber("Ana", Set.of("Python")));
        manager.subscribe(new UserSubscriber("Carlos", Set.of("Java", "Design")));

        manager.publish("Java", "Edicao #1: Novidades do Java 21!");
        manager.publish("Python", "Edicao #2: Inteligencia Artificial com Python!");
        manager.publish("Design", "Edicao #3: Principios de Design Patterns!");
    }
}