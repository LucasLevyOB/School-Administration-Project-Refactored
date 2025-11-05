package pkgfinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public abstract class AbstractFeesFrame extends javax.swing.JFrame {

    protected void populateTable(DefaultTableModel model) {
        clearModel(model);
        try (Connection connection = DatabaseConnectionManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(getQuery());
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                model.addRow(mapRow(resultSet));
            }
        } catch (SQLException ex) {
            handleDataError(ex);
        }
    }

    private void clearModel(DefaultTableModel model) {
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
    }

    protected void handleDataError(SQLException ex) {
        JOptionPane.showMessageDialog(this, "Erro ao carregar dados: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }

    protected abstract String getQuery();

    protected abstract Object[] mapRow(ResultSet resultSet) throws SQLException;
}
