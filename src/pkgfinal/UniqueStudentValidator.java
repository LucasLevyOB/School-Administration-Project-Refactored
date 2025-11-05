package pkgfinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.function.Supplier;

public class UniqueStudentValidator implements Validator {

    private final Supplier<String> scholarNumberSupplier;

    public UniqueStudentValidator(Supplier<String> scholarNumberSupplier) {
        this.scholarNumberSupplier = scholarNumberSupplier;
    }

    @Override
    public ValidationResult validate() {
        String value = scholarNumberSupplier.get();
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.fail("Scholar Number é obrigatório.");
        }
        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT 1 FROM StdRec WHERE SchNo = ?")) {
            statement.setString(1, value.trim());
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return ValidationResult.fail("Scholar Number já cadastrado.");
            }
        } catch (SQLException ex) {
            return ValidationResult.fail("Erro ao validar Scholar Number: " + ex.getMessage());
        }
        return ValidationResult.ok();
    }
}
