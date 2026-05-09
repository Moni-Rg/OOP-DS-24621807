package jsonparser;

/** Represents a JSON string value. */
public class JsonString extends JsonValue {
    private String value;

    public JsonString(String value) { this.value = value; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public static String escape(String text) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            switch (c) {
                case '"' -> result.append("\\\"");
                case '\\' -> result.append("\\\\");
                case '\n' -> result.append("\\n");
                case '\r' -> result.append("\\r");
                case '\t' -> result.append("\\t");
                default -> result.append(c);
            }
        }
        return result.toString();
    }

    @Override public String toPrettyString(int indent) { return toCompactString(); }
    @Override public String toCompactString() { return "\"" + escape(value) + "\""; }
}
