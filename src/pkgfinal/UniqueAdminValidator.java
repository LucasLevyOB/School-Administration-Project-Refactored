package pkgfinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.function.Supplier;

public class UniqueAdminValidator implements Validator {

    private final Supplier<String> adminIdSupplier;

    public UniqueAdminValidator(Supplier<String> adminIdSupplier) {
        this.adminIdSupplier = adminIdSupplier;
    }

    @Override
    public ValidationResult validate() {
        String value = adminIdSupplier.get();
        if (value == null || value.trim().isEmpty()) {
            return ValidationResult.fail("Admin ID é obrigatório.");
        }
        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT 1 FROM adminlogin WHERE ID = ?")) {
            statement.setString(1, value.trim());
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return ValidationResult.fail("Admin ID já cadastrado.");
            }
        } catch (SQLException ex) {
            return ValidationResult.fail("Erro ao validar Admin ID: " + ex.getMessage());
        }
        return ValidationResult.ok();
    }
}
