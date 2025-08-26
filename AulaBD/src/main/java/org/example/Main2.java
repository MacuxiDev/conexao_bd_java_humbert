package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Main2 {
    public static void main(String[] args) {
        List<Cliente> clientes = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexao = DriverManager.getConnection
                    ("jdbc:mysql://107.161.183.247/humbertomo_aula",
                            "humbertomo_aula", "Aula01Aula01!");
            PreparedStatement st = conexao.prepareStatement("SELECT * FROM Cliente");

            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                System.out.println("ID = " + rs.getInt("id"));
                System.out.println("Nome = " + rs.getString("nome"));
                System.out.println("Idade = " + rs.getInt("idade"));
                System.out.println("#######################################");


            }
            conexao.close();
        } catch (ClassNotFoundException e) {
            System.out.println("Classe do bd nao carregada.");

        } catch (SQLException e) {
            System.out.println("Erro SQL: " + e.getMessage());
        }


    }
}
