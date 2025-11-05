package pkgfinal;

import java.util.function.Supplier;

public class NumericValidator implements Validator {

    private final Supplier<String> supplier;
    private final String fieldName;

    public NumericValidator(Supplier<String> supplier, String fieldName) {
        this.supplier = supplier;
        this.fieldName = fieldName;
    }

    @Override
    public ValidationResult validate() {
        String value = supplier.get();
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.fail(fieldName + " é obrigatório.");
        }
        try {
            Integer.parseInt(value.trim());
            return ValidationResult.ok();
        } catch (NumberFormatException ex) {
            return ValidationResult.fail(fieldName + " deve ser numérico.");
        }
    }
}
