package org.example;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cliente c;
        c = new Cliente();
        c.setNome("José");
        c.setIdade(30);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexao = DriverManager.getConnection
                    ("jdbc:mysql://107.161.183.247/humbertomo_aula",
                            "humbertomo_aula","Aula01Aula01!");
            PreparedStatement st = conexao.prepareStatement("INSERT INTO Cliente Values(null,?,?)");
            st.setString(1, c.getNome());
            st.setInt(2,c.getIdade());
            st.executeUpdate();

            conexao.close();
       } catch (ClassNotFoundException e) {
           System.out.println("Classe do bd nao carregada.");

        } catch (SQLException e) {
          System.out.println("Erro SQL: " + e.getMessage());
        }

    }
}