package pkgfinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.function.Supplier;

public class UniqueTeacherValidator implements Validator {

    private final Supplier<String> teacherIdSupplier;

    public UniqueTeacherValidator(Supplier<String> teacherIdSupplier) {
        this.teacherIdSupplier = teacherIdSupplier;
    }

    @Override
    public ValidationResult validate() {
        String value = teacherIdSupplier.get();
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.fail("Teacher ID é obrigatório.");
        }
        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT 1 FROM TeacherRec WHERE Tid = ?")) {
            statement.setString(1, value.trim());
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return ValidationResult.fail("Teacher ID já cadastrado.");
            }
        } catch (SQLException ex) {
            return ValidationResult.fail("Erro ao validar Teacher ID: " + ex.getMessage());
        }
        return ValidationResult.ok();
    }
}
