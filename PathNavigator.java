package jsonparser;

/** Base class for all JSON values. */
public abstract class JsonValue {
    /** Converts the value to formatted JSON text. */
    public abstract String toPrettyString(int indent);

    /** Converts the value to one-line JSON text. */
    public abstract String toCompactString();

    protected String spaces(int count) {
        return " ".repeat(Math.max(0, count));
    }
}
