package jsonparser;

/** Represents the null JSON value. */
public class JsonNull extends JsonValue {
    @Override public String toPrettyString(int indent) { return "null"; }
    @Override public String toCompactString() { return "null"; }
}
