package com.vignan;

import jakarta.persistence.*;

@Entity
@Table(name = "exam_score")
public class ExamScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(name = "subject")
    private String subject;

    @Column(name = "score")
    private double score;

    // Getters, Setters, and Constructors...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }
    public ExamScore() { super(); }
    public ExamScore(int id, Student student, String subject, double score) {
        super();
        this.id = id;
        this.student = student;
        this.subject = subject;
        this.score = score;
    }
}