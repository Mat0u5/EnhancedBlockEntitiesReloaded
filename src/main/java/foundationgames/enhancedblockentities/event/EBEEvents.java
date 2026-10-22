package foundationgames.enhancedblockentities.event;

import net.mat0u5.matlib.events.Event;
import net.mat0u5.matlib.events.EventFactory;

public enum EBEEvents {;
    public static final Event<Runnable> RESOURCE_RELOAD = EventFactory.createClient(Runnable.class,
            listeners -> () -> EventFactory.dispatch(listeners, Runnable::run));
}
