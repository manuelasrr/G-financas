public class Phone {
    private final String value;

    public Phone(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be null or blank.");
        }

        String normalized = value.replaceAll("[^0-9]", "");

        if (normalized.length() < 10 || normalized.length() > 13) {
            throw new IllegalArgumentException("Invalid phone number.");
        }

        this.value = normalized;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}