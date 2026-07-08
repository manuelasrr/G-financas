public class Cnpj extends Document {

    public Cnpj(String value) {
        super(value);
    }

    @Override
    protected void validate(String value) {
        if (value.length() != 14) {
            throw new IllegalArgumentException("CNPJ must contain 14 digits.");
        }
    }
}