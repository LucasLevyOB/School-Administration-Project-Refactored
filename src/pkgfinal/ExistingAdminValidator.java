package pkgfinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.function.Supplier;

public class ExistingAdminValidator implements Validator {

    private final Supplier<String> adminIdSupplier;

    public ExistingAdminValidator(Supplier<String> adminIdSupplier) {
        this.adminIdSupplier = adminIdSupplier;
    }

    @Override
    public ValidationResult validate() {
        String adminId = adminIdSupplier.get();
        if (adminId == null || adminId.trim().isEmpty()) {
            return ValidationResult.fail("Admin ID é obrigatório.");
        }
        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT 1 FROM adminlogin WHERE ID = ?")) {
            statement.setString(1, adminId.trim());
            ResultSet rs = statement.executeQuery();
            if (!rs.next()) {
                return ValidationResult.fail("Admin ID não encontrado.");
            }
        } catch (SQLException ex) {
            return ValidationResult.fail("Erro ao validar Admin ID: " + ex.getMessage());
        }
        return ValidationResult.ok();
    }
}
