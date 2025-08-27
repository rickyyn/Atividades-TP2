package br.edu.fatecpg.sistema.controller;
import br.edu.fatecpg.sistema.model.Banco;
import br.edu.fatecpg.sistema.model.Tarefa;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TarefaController {
    public String inserirTarefa(int id,boolean status ,String nm_tarefa, String categoria){
        String query = "INSERT INTO tarefa (id,status,nm_tarefa ,categoria) VALUES(?,?,?,?)";
        try(var conexao = Banco.conectar()){
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setInt(1, id);
            stmt.setBoolean(2,status);
            stmt.setString(3, nm_tarefa);
            stmt.setString(4, categoria);
            stmt.execute();
            return "Gravado com sucesso";

        }catch (Exception e){
            return e.getMessage();
        }
    }
    public String mostrarTarefas(){
        String query = "SELECT * FROM tarefa";
        List<Tarefa> ts = new ArrayList<>();
        try(var conexao = Banco.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                ts.add(new Tarefa(rs.getInt("id"),
                        rs.getBoolean("status"),
                        rs.getString("nm_tarefa"),
                        rs.getString("categoria")));

            }
            return ts.toString();
        } catch (Exception e){
            return e.getMessage();
        }
    }
    public String deletarTarefas(int id){
        String query = "DELETE FROM tarefa WHERE id = ?";
        try(var conexao = Banco.conectar()){
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return "Deletado com sucesso";

        }catch (Exception e){
            return e.getMessage();
        }
    }
    public String editarTarefa(int id,boolean status ,String nm_tarefa, String categoria){
        String query = "UPDATE tarefa SET status = ?, nm_tarefa = ?, categoria = ? WHERE id = ?";
        try(var conexao = Banco.conectar()){
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setBoolean(1,status);
            stmt.setString(2, nm_tarefa);
            stmt.setString(3, categoria);
            stmt.setInt(4, id);
            stmt.executeUpdate();
            return "Atualizado com sucesso";

        }catch (Exception e){
            return e.getMessage();
        }
    }
    public String atualizarStatus(int id){
        String query = "UPDATE tarefa SET status = true WHERE id = ?";
        try(var conexao = Banco.conectar()){
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return "Atividade concluida";

        }catch (Exception e){
            return e.getMessage();
        }
    }
    public String ListarCategorias(String categoria){
        String query = "SELECT * FROM tarefa WHERE categoria = ?";
        List<Tarefa> ts = new ArrayList<>();
        try(var conexao = Banco.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setString(1, categoria);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                ts.add(new Tarefa(rs.getInt("id"),
                        rs.getBoolean("status"),
                        rs.getString("nm_tarefa"),
                        rs.getString("categoria")));

            }
            return ts.toString();
        } catch (Exception e){
            return e.getMessage();
        }
    }

    public String ListarStatus(boolean status){
        String query = "SELECT * FROM tarefa WHERE status = ?";
        List<Tarefa> ts = new ArrayList<>();
        try(var conexao = Banco.conectar()) {
            PreparedStatement stmt = conexao.prepareStatement(query);
            stmt.setBoolean(1, status);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                ts.add(new Tarefa(rs.getInt("id"),
                        rs.getBoolean("status"),
                        rs.getString("nm_tarefa"),
                        rs.getString("categoria")));

            }
            return ts.toString();
        } catch (Exception e){
            return e.getMessage();
        }
    }

}
