package java0331;

/**
 * @author sunhang
 * @data 2022/4/1 - 21:41
 */
public class Teacher {
    private String teacher_name;
    private String job_number;
    private String title;
    static int work_time=2011;
    private String main_course;

    public void setTeacher_name(String teacher_name) {
        this.teacher_name = teacher_name;
    }

    public String getTeacher_name() {
        return teacher_name;
    }

    public void setJob_number(String job_number) {
        this.job_number = job_number;
    }

    public String getJob_number() {
        return job_number;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setMain_course(String main_course) {
        this.main_course = main_course;
    }

    public String getMain_course() {
        return main_course;
    }

    public String toString(){
        return "teacher name:"+teacher_name+",job number:"+job_number+",title:"+title+
                ",main course:"+main_course;
    }

    public static void main (String args[]){
        Teacher sun = new Teacher();
        sun.setTeacher_name("sunhang");
        sun.setJob_number("21200107138");
        sun.setTitle("teacher");
//        sun.setWork_time(2011);
        sun.setMain_course("Object-oriented programming");
        System.out.println(sun);
        int work_year =2022-work_time;
        if (work_year>=5){
            System.out.println("Can be promoted");
        }else {
            System.out.println("No promotion is permitted");
        }
    }
}
