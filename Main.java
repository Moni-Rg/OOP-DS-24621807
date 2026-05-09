package jsonparser;

/** Represents true or false in JSON. */
public class JsonBoolean extends JsonValue {
    private boolean value;
    public JsonBoolean(boolean value) { this.value = value; }
    public boolean getValue() { return value; }
    @Override public String toPrettyString(int indent) { return Boolean.toString(value); }
    @Override public String toCompactString() { return Boolean.toString(value); }
}
