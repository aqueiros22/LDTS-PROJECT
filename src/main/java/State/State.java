package State;

public abstract class State<T> {
    private final T mod;

    public State(T mod) {
        this.mod = mod;
    }
    public T getMod() {
        return mod;
    }
}
