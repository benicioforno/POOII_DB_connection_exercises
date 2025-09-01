package org.example.Model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Ideia {
    private int id;
    private String titulo;
    private String descricao;
    private Urgencia urgencia;

    public Ideia(){}

    public Ideia(String titulo, String descricao, Urgencia urgencia) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.urgencia = urgencia;
    }

    public static Connection getConexao(){
        String login = "postgres";
        String senha = "1234";
        String url = "jdbc:postgresql://localhost:5432/Ideia";

        try{
            Class.forName("org.postgresql.Driver");
            Connection connection = DriverManager.getConnection(url, login, senha);
            return connection;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void inserir() {
        String sql = "INSERT INTO \"Ideia\" (titulo, descricao, urgência) VALUES (?, ?, ?)";

        try (Connection connection = Ideia.getConexao();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, this.titulo);
            preparedStatement.setString(2, this.descricao);
            preparedStatement.setInt(3, this.urgencia.getNivel());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deletar(){
        String sql = "DELETE FROM \"Ideia\" WHERE id = ?";

        try(Connection connection = Ideia.getConexao();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, this.id);

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Ideia> listar(){
        List<Ideia> ideias = new ArrayList<>();

        String sql = "SELECT * FROM \"Ideia\"";

        try(Connection connection = Ideia.getConexao();
            Statement statement = connection.createStatement()) {

            ResultSet resultSet = statement.executeQuery(sql);

            while(resultSet.next()){
                Ideia ideia = new Ideia();
                ideia.setId(resultSet.getInt("id"));
                ideia.setTitulo(resultSet.getString("titulo"));
                ideia.setDescricao(resultSet.getString("descricao"));
                ideia.setUrgencia(Urgencia.fromNivel(resultSet.getInt("urgência")));
                ideias.add(ideia);
            }
            return new ArrayList<>(ideias);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Urgencia getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(Urgencia urgencia) {
        this.urgencia = urgencia;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Ideia ideia)) return false;
        return getId() == ideia.getId() && Objects.equals(getTitulo(), ideia.getTitulo()) && Objects.equals(getDescricao(), ideia.getDescricao()) && getUrgencia() == ideia.getUrgencia();
    }

    @Override
    public String toString() {
        return "Ideia{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", urgencia=" + urgencia +
                '}';
    }
}
