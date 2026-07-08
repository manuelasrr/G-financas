public abstract class Document {
    private final String value;

    public Document(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Document cannot be null or blank.");
        }
        this.value = normalize(value);
        validate(this.value);
    }

    protected String normalize(String value) {
        return value.replaceAll("[^0-9]", "");
    }

    protected abstract void validate(String value);

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}