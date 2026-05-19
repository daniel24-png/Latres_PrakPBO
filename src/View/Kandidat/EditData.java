package View.Kandidat;

import Controller.ControllerKandidat;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditData extends JFrame {
    ControllerKandidat controller;
    
    public JTextField tfNama, tfWriting, tfCoding, tfInterview;
    public JComboBox<String> cbPath;
    public JButton btnUpdate, btnKembali;

    public EditData(String nama, String path, double writing, double coding, double interview) {
        setTitle("Edit Data Kandidat");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);
        setSize(400, 400);
        setLocationRelativeTo(null);

        JLabel lNama = new JLabel("Nama");
        lNama.setBounds(50, 20, 100, 20);
        add(lNama);
        tfNama = new JTextField(nama);
        tfNama.setBounds(50, 40, 280, 25);
        tfNama.setEditable(false); // tidak boleh ubah primary key
        add(tfNama);

        JLabel lPath = new JLabel("Path");
        lPath.setBounds(50, 70, 100, 20);
        add(lPath);
        String[] paths = {"Android Developer", "Web Developer"};
        cbPath = new JComboBox<>(paths);
        cbPath.setBounds(50, 90, 280, 25);
        cbPath.setSelectedItem(path);
        add(cbPath);

        JLabel lWriting = new JLabel("Writing Exam");
        lWriting.setBounds(50, 120, 100, 20);
        add(lWriting);
        tfWriting = new JTextField(String.valueOf(writing));
        tfWriting.setBounds(50, 140, 280, 25);
        add(tfWriting);

        JLabel lCoding = new JLabel("Coding Test");
        lCoding.setBounds(50, 170, 100, 20);
        add(lCoding);
        tfCoding = new JTextField(String.valueOf(coding));
        tfCoding.setBounds(50, 190, 280, 25);
        add(tfCoding);

        JLabel lInterview = new JLabel("Interview Test");
        lInterview.setBounds(50, 220, 100, 20);
        add(lInterview);
        tfInterview = new JTextField(String.valueOf(interview));
        tfInterview.setBounds(50, 240, 280, 25);
        add(tfInterview);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(50, 290, 130, 30);
        add(btnUpdate);

        btnKembali = new JButton("Kembali");
        btnKembali.setBounds(200, 290, 130, 30);
        add(btnKembali);

        controller = new ControllerKandidat(this);

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.update(EditData.this);
            }
        });

        btnKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ViewData();
            }
        });

        setVisible(true);
    }
}
