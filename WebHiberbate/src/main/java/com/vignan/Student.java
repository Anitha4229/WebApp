package com.vignan;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "class_name")
    private String className;

    // Relationship mapping is correct for cascading deletes
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ExamScore> examScores;

    // Getters, Setters, and Constructors...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    public List<ExamScore> getExamScores() { return examScores; }
    public void setExamScores(List<ExamScore> examScores) { this.examScores = examScores; }
    public Student() { super(); }
    public Student(int id, String name, String className) {
        super();
        this.id = id;
        this.name = name;
        this.className = className;
    }
}