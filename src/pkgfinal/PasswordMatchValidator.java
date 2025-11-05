package pkgfinal;

import java.util.function.Supplier;

public class PasswordMatchValidator implements Validator {

    private final Supplier<String> firstPassword;
    private final Supplier<String> secondPassword;

    public PasswordMatchValidator(Supplier<String> firstPassword, Supplier<String> secondPassword) {
        this.firstPassword = firstPassword;
        this.secondPassword = secondPassword;
    }

    @Override
    public ValidationResult validate() {
        String first = firstPassword.get();
        String second = secondPassword.get();
        if (first == null || second == null) {
            return ValidationResult.fail("Senhas inválidas.");
        }
        if (!first.equals(second)) {
            return ValidationResult.fail("As senhas não conferem.");
        }
        return ValidationResult.ok();
    }
}
