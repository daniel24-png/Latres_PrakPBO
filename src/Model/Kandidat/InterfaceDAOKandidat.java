/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Kandidat;

/**
 *
 * @author Daniel Requel
 */
import java.util.List;

public interface InterfaceDAOKandidat {
    void insert(ModelKandidat kandidat);
    void update(ModelKandidat kandidat);
    void delete(String nama);
    List<ModelKandidat> getAll();
}
