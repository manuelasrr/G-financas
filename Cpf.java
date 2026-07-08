public class Cpf extends Document {
    public Cpf(String value) {
        super(value);
    }

    @Override
    protected void validate(String value) {
        if (value.length() != 11) {
            throw new IllegalArgumentException("CPF must contain 11 digits.");
        }
    }
}