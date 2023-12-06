package Options;

public abstract class GameOption {

    protected boolean isAutoActivated = false;

    public abstract String activate();

    public boolean isAutoActivated() {
        return isAutoActivated;
    }
}