package pkgfinal;

import java.util.function.Supplier;

public class RequiredFieldValidator implements Validator {

    private final Supplier<String> supplier;
    private final String fieldName;

    public RequiredFieldValidator(Supplier<String> supplier, String fieldName) {
        this.supplier = supplier;
        this.fieldName = fieldName;
    }

    @Override
    public ValidationResult validate() {
        String value = supplier.get();
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.fail(fieldName + " é obrigatório.");
        }
        return ValidationResult.ok();
    }
}
