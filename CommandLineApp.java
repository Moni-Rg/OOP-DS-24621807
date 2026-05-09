package jsonparser;

/** Represents a JSON number value. */
public class JsonNumber extends JsonValue {
    private String value;
    public JsonNumber(String value) { this.value = value; }
    public String getValue() { return value; }
    @Override public String toPrettyString(int indent) { return value; }
    @Override public String toCompactString() { return value; }
}
