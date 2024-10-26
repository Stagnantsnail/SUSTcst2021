package dto;

public class StudentScore {
    private int id; // 序号
    private String className; // 班级
    private String stuName; // 姓名
    private double grade; // 成绩
    private String remark; // 备注

    // 构造方法
    public StudentScore(int id, String className, String stuName, double grade, String remark) {
        this.id = id;
        this.className = className;
        this.stuName = stuName;
        this.grade = grade;
        this.remark = remark;
    }

    // Getter 和 Setter 方法
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    public String getStuName() { return stuName; }
    public void setStuName(String stuName) { this.stuName = stuName; }
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}