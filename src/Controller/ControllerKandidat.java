package Controller;

import Model.Kandidat.*;
import View.Kandidat.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class ControllerKandidat {
    ViewData view;
    InputData inputView;
    EditData editView;
    InterfaceDAOKandidat dao;
    List<ModelKandidat> listKandidat;

    public ControllerKandidat(ViewData view) {
        this.view = view;
        dao = new DAOKandidat();
    }

    public ControllerKandidat(InputData inputView) {
        this.inputView = inputView;
        dao = new DAOKandidat();
    }

    public ControllerKandidat(EditData editView) {
        this.editView = editView;
        dao = new DAOKandidat();
    }

    public void isiTable() {
        listKandidat = dao.getAll();
        String[] header = { "Name", "Path", "Writing", "Coding", "Interview", "Score", "Status" };
        DefaultTableModel model = new DefaultTableModel(header, 0);

        for (ModelKandidat k : listKandidat) {
            Object[] row = {
                    k.getNama(), k.getPath(), k.getWriting(),
                    k.getCoding(), k.getInterview(), k.getScore(), k.getStatus()
            };
            model.addRow(row);
        }
        view.tabelKandidat.setModel(model);
    }

    public void insert() {
        try {
            ModelKandidat k = new ModelKandidat();
            k.setNama(view.tfNama.getText());
            k.setPath((String) view.cbPath.getSelectedItem());

            double writing = Double.parseDouble(view.tfWriting.getText());
            double coding = Double.parseDouble(view.tfCoding.getText());
            double interview = Double.parseDouble(view.tfInterview.getText());

            // Validasi rentang 0-100
            if (writing < 0 || writing > 100 || coding < 0 || coding > 100 || interview < 0 || interview > 100) {
                JOptionPane.showMessageDialog(null, "Nilai harus berada di rentang 0 - 100!");
                return;
            }

            k.setWriting(writing);
            k.setCoding(coding);
            k.setInterview(interview);

            // Hitung Skor Akhir
            double score = (writing + coding + interview) / 3.0;
            k.setScore(score);

            // Tentukan Status
            if (score >= 85) {
                k.setStatus("DITERIMA");
            } else {
                k.setStatus("TIDAK DITERIMA");
            }

            dao.insert(k);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Input nilai harus berupa angka!");
        }
    }

    public void insert(InputData viewInput) {
        try {
            ModelKandidat k = new ModelKandidat();
            k.setNama(viewInput.tfNama.getText());
            k.setPath((String) viewInput.cbPath.getSelectedItem());

            double writing = Double.parseDouble(viewInput.tfWriting.getText());
            double coding = Double.parseDouble(viewInput.tfCoding.getText());
            double interview = Double.parseDouble(viewInput.tfInterview.getText());

            if (writing < 0 || writing > 100 || coding < 0 || coding > 100 || interview < 0 || interview > 100) {
                JOptionPane.showMessageDialog(null, "Nilai harus berada di rentang 0 - 100!");
                return;
            }

            k.setWriting(writing);
            k.setCoding(coding);
            k.setInterview(interview);

            double score = (writing + coding + interview) / 3.0;
            k.setScore(score);
            k.setStatus(score >= 85 ? "DITERIMA" : "TIDAK DITERIMA");

            dao.insert(k);
            
            viewInput.dispose(); // Tutup form input
            new ViewData(); // Buka kembali ViewData (atau refresh jika di-handle dari sana)
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Input nilai harus berupa angka!");
        }
    }

    public void update() {
        try {
            ModelKandidat k = new ModelKandidat();
            k.setNama(view.tfNama.getText());
            k.setPath((String) view.cbPath.getSelectedItem());
            double writing = Double.parseDouble(view.tfWriting.getText());
            double coding = Double.parseDouble(view.tfCoding.getText());
            double interview = Double.parseDouble(view.tfInterview.getText());

            double score = (writing + coding + interview) / 3.0;
            k.setScore(score);
            k.setStatus(score >= 85 ? "DITERIMA" : "TIDAK DITERIMA");

            dao.update(k);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Update: Cek kembali inputan Anda.");
        }
    }

    public void update(EditData viewEdit) {
        try {
            ModelKandidat k = new ModelKandidat();
            k.setNama(viewEdit.tfNama.getText());
            k.setPath((String) viewEdit.cbPath.getSelectedItem());
            double writing = Double.parseDouble(viewEdit.tfWriting.getText());
            double coding = Double.parseDouble(viewEdit.tfCoding.getText());
            double interview = Double.parseDouble(viewEdit.tfInterview.getText());

            double score = (writing + coding + interview) / 3.0;
            k.setScore(score);
            k.setStatus(score >= 85 ? "DITERIMA" : "TIDAK DITERIMA");

            dao.update(k);

            viewEdit.dispose(); // Tutup form edit
            new ViewData(); // Buka kembali ViewData
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Update: Cek kembali inputan Anda.");
        }
    }

    public void delete() {
        String nama = view.tfNama.getText();
        if (!nama.isEmpty()) {
            dao.delete(nama);
        } else {
            JOptionPane.showMessageDialog(null, "Pilih data yang akan dihapus terlebih dahulu!");
        }
    }
}