package org.vinicius.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL = "jdbc:postgresql://localhost:5432/gerenciamento_tarefas_db";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "suaSenhaAqui";

    public static Connection conectar() {

        try {
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar com banco de dados",e);
        }
    }


}
