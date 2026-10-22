package foundationgames.enhancedblockentities.event;

//? if < 1.20 {
/*import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
*///?} else {
import net.mat0u5.matlib.events.Event;
import net.mat0u5.matlib.events.EventFactory;
//?}

public enum EBEEvents {;
    //? if < 1.20 {
    /*public static final Event<Runnable> RESOURCE_RELOAD = new Event<>(callbacks -> () -> {
        for (var event : callbacks) {
            event.run();
        }
    });

    public static final class Event<T> {
        private final List<T> callbacks = new CopyOnWriteArrayList<>();
        private final T invoker;

        public Event(Function<List<T>, T> combiner) {
            this.invoker = combiner.apply(this.callbacks);
        }

        public void register(T callback) {
            this.callbacks.add(callback);
        }

        public T invoker() {
            return this.invoker;
        }
    }
    *///?} else {
    public static final Event<Runnable> RESOURCE_RELOAD = EventFactory.createClient(Runnable.class,
            listeners -> () -> EventFactory.dispatch(listeners, Runnable::run));
    //?}
}
