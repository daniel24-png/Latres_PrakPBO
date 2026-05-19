/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Kandidat;

/**
 *
 * @author Daniel Requel
 */

public class ModelKandidat extends Person {
    private String path;
    private double writing;
    private double coding;
    private double interview;
    private double score;
    private String status;

    // Encapsulation: Getter dan Setter
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public double getWriting() { return writing; }
    public void setWriting(double writing) { this.writing = writing; }

    public double getCoding() { return coding; }
    public void setCoding(double coding) { this.coding = coding; }

    public double getInterview() { return interview; }
    public void setInterview(double interview) { this.interview = interview; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}