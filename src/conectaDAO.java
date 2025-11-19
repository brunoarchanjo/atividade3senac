import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class conectaDAO {

    public Connection connectDB() {
        Connection conn = null;

        try {
            // 1. Tenta carregar o driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Tenta estabelecer a conexão
            String url = "jdbc:mysql://localhost:3306/uc11?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "Bruno100195!";
            conn = DriverManager.getConnection(url, user, password);

        } catch (ClassNotFoundException e) {
            // Se o arquivo JAR do driver não estiver nas bibliotecas do projeto
            JOptionPane.showMessageDialog(null, "Driver JDBC não encontrado. Verifique o Connector/J.");
            // Imprime o erro detalhado no console da IDE
            e.printStackTrace(); 
            
        } catch (SQLException erro) {
            // Se houver erro de conexão (servidor off, credenciais erradas, banco inexistente)
            JOptionPane.showMessageDialog(null, "Erro de Conexão com o Banco de Dados. Verifique o MySQL Server e as credenciais.");
            // Imprime o erro detalhado no console da IDE
            erro.printStackTrace(); 
        }

        // Se houver qualquer erro, 'conn' será 'null' (causando o erro 'conn is null' no DAO)
        return conn;
    }
}