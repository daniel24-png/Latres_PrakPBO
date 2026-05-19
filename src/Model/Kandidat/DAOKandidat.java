/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Daniel Requel
 */
package Model.Kandidat;

import Model.Connector;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DAOKandidat implements InterfaceDAOKandidat {
    Connector conn = new Connector();

    @Override
    public void insert(ModelKandidat kandidat) {
        try {
            String query = "INSERT INTO recruit (nama, path, writing, coding, interview, score, status) VALUES ('" 
                + kandidat.getNama() + "', '" 
                + kandidat.getPath() + "', '" 
                + kandidat.getWriting() + "', '" 
                + kandidat.getCoding() + "', '" 
                + kandidat.getInterview() + "', '" 
                + kandidat.getScore() + "', '" 
                + kandidat.getStatus() + "')";
            conn.statement.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Data Berhasil Ditambahkan");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error Insert: " + ex.getMessage());
        }
    }

    @Override
    public void update(ModelKandidat kandidat) {
        try {
            String query = "UPDATE recruit SET path='" + kandidat.getPath() 
                + "', writing='" + kandidat.getWriting() 
                + "', coding='" + kandidat.getCoding() 
                + "', interview='" + kandidat.getInterview() 
                + "', score='" + kandidat.getScore() 
                + "', status='" + kandidat.getStatus() 
                + "' WHERE nama='" + kandidat.getNama() + "'";
            conn.statement.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Data Berhasil Diupdate");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error Update: " + ex.getMessage());
        }
    }

    @Override
    public void delete(String nama) {
        try {
            String query = "DELETE FROM recruit WHERE nama='" + nama + "'";
            conn.statement.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error Delete: " + ex.getMessage());
        }
    }

    @Override
    public List<ModelKandidat> getAll() {
        List<ModelKandidat> listKandidat = new ArrayList<>();
        try {
            String query = "SELECT * FROM recruit";
            ResultSet rs = conn.statement.executeQuery(query);
            while (rs.next()) {
                ModelKandidat mk = new ModelKandidat();
                mk.setNama(rs.getString("nama"));
                mk.setPath(rs.getString("path"));
                mk.setWriting(rs.getDouble("writing"));
                mk.setCoding(rs.getDouble("coding"));
                mk.setInterview(rs.getDouble("interview"));
                mk.setScore(rs.getDouble("score"));
                mk.setStatus(rs.getString("status"));
                listKandidat.add(mk);
            }
        } catch (Exception ex) {
            System.out.println("Error Get All: " + ex.getMessage());
        }
        return listKandidat;
    }
}
