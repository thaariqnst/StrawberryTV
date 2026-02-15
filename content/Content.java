package content;

public abstract class Content {
    protected String title;
    protected String type;

    public Content(String title, String type) {
        this.title = title;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return type + ": " + title;
    }
}
