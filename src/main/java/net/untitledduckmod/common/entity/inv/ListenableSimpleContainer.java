package net.untitledduckmod.common.entity.inv;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;

import java.util.ArrayList;
import java.util.List;

public class ListenableSimpleContainer extends SimpleContainer {
    private final List<ChangeListener> listeners = new ArrayList<>();

    public ListenableSimpleContainer(int size) {
        super(size);
    }

    public void addChangeListener(ChangeListener listener) {
        this.listeners.add(listener);
    }

    public void removeChangeListener(ChangeListener listener) {
        this.listeners.remove(listener);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        for (ChangeListener listener : this.listeners) {
            listener.containerChanged(this);
        }
    }

    public interface ChangeListener {
        void containerChanged(Container container);
    }
}
