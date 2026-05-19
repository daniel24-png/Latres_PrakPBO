package View.Kandidat;

import Controller.ControllerKandidat;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class ViewData extends JFrame {
    ControllerKandidat controller;
    
    public JTable tabelKandidat;
    public JScrollPane scrollPane;
    
    public JTextField tfNama, tfWriting, tfCoding, tfInterview;
    public JComboBox<String> cbPath;
    public JButton btnAdd, btnUpdate, btnDelete, btnClear;

    public ViewData() {
        setTitle("Sistem Rekrutmen Magang PT. OOP");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setSize(800, 500);
        setLocationRelativeTo(null);

        // Inisialisasi Komponen UI
        tabelKandidat = new JTable();
        scrollPane = new JScrollPane(tabelKandidat);
        scrollPane.setBounds(20, 20, 500, 400);
        add(scrollPane);

        JLabel lNama = new JLabel("Name");
        lNama.setBounds(540, 20, 100, 20);
        add(lNama);
        tfNama = new JTextField();
        tfNama.setBounds(540, 40, 200, 25);
        add(tfNama);

        JLabel lPath = new JLabel("Path");
        lPath.setBounds(540, 70, 100, 20);
        add(lPath);
        String[] paths = {"Android Dev", "Web Dev"};
        cbPath = new JComboBox<>(paths);
        cbPath.setBounds(540, 90, 200, 25);
        add(cbPath);

        JLabel lWriting = new JLabel("Writing");
        lWriting.setBounds(540, 120, 100, 20);
        add(lWriting);
        tfWriting = new JTextField();
        tfWriting.setBounds(540, 140, 200, 25);
        add(tfWriting);

        JLabel lCoding = new JLabel("Coding");
        lCoding.setBounds(540, 170, 100, 20);
        add(lCoding);
        tfCoding = new JTextField();
        tfCoding.setBounds(540, 190, 200, 25);
        add(tfCoding);

        JLabel lInterview = new JLabel("Interview");
        lInterview.setBounds(540, 220, 100, 20);
        add(lInterview);
        tfInterview = new JTextField();
        tfInterview.setBounds(540, 240, 200, 25);
        add(tfInterview);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(540, 280, 200, 25);
        add(btnAdd);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(540, 310, 200, 25);
        add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(540, 340, 200, 25);
        add(btnDelete);

        btnClear = new JButton("Clear");
        btnClear.setBounds(540, 370, 200, 25);
        add(btnClear);

        // Logika Controller
        controller = new ControllerKandidat(this);
        controller.isiTable();

        // Action Listeners
        btnAdd.addActionListener(e -> {
            controller.insert();
            controller.isiTable();
            clearFields();
        });

        btnUpdate.addActionListener(e -> {
            controller.update();
            controller.isiTable();
            clearFields();
        });

        btnDelete.addActionListener(e -> {
            controller.delete();
            controller.isiTable();
            clearFields();
        });

        btnClear.addActionListener(e -> clearFields());

        tabelKandidat.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int baris = tabelKandidat.getSelectedRow();
                if (baris >= 0) {
                    tfNama.setText(tabelKandidat.getValueAt(baris, 0).toString());
                    cbPath.setSelectedItem(tabelKandidat.getValueAt(baris, 1).toString());
                    tfWriting.setText(tabelKandidat.getValueAt(baris, 2).toString());
                    tfCoding.setText(tabelKandidat.getValueAt(baris, 3).toString());
                    tfInterview.setText(tabelKandidat.getValueAt(baris, 4).toString());
                    tfNama.setEditable(false); // Kunci primary key agar tidak diubah saat update
                }
            }
        });

        setVisible(true);
    }

    private void clearFields() {
        tfNama.setText("");
        tfNama.setEditable(true);
        tfWriting.setText("");
        tfCoding.setText("");
        tfInterview.setText("");
        cbPath.setSelectedIndex(0);
    }
}