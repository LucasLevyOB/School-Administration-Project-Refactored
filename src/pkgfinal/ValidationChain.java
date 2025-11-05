package pkgfinal;

import java.util.ArrayList;
import java.util.List;

public class ValidationChain {

    private final List<Validator> validators = new ArrayList<>();

    public ValidationChain add(Validator validator) {
        validators.add(validator);
        return this;
    }

    public ValidationResult validate() {
        for (Validator validator : validators) {
            ValidationResult result = validator.validate();
            if (!result.isValid()) {
                return result;
            }
        }
        return ValidationResult.ok();
    }
}
