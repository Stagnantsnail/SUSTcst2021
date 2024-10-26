package Pojo;

import java.util.Objects;

public class Student {
    private String  id;
    private String name;
    private String studentClass;
    private String subject;
    private Double score;

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        Student student = (Student) o;
//        return Objects.equals(id, student.id) &&
//                Objects.equals(name, student.name) &&
//                Objects.equals(studentClass, student.studentClass) &&
//                Objects.equals(subject, student.subject) &&
//                Objects.equals(score, student.score);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id, name, studentClass, subject, score);
//    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", studentClass='" + studentClass + '\'' +
                ", subject='" + subject + '\'' +
                ", score=" + score +
                '}';
    }
    public String toJson(){
        return "{\"id\":\""+id+"\",\"name\":\""+name+"\",\"studentClass\":\""+studentClass+"\",\"subject\":\""+subject+"\",\"score\":\""+score+"\"}";
    }
}
