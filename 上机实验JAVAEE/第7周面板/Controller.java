@RequestMapping(value = "/", method = RequestMethod.GET)
public String index(Model model) {
    Student student1 = new Student("孙满江", "sun990", "67887565", "南京", "财务部");
    studentService.addStudent(student1);
    Student student2 = new Student("王小江", "wang990", "67887565", "上海", "市场部");
    studentService.addStudent(student2);
    return "index";
}

@RequestMapping(value = "/test", method = RequestMethod.GET)
public String test(Model model) {
    Student student1 = studentService.getStudentByName("孙满江");
    model.addAttribute("student1", student1);
    
    student1.setPhone("68887566");
    student1.setDepartment("财务部");
    studentService.updateStudent(student1);
    model.addAttribute("updatedStudent1", studentService.getStudentByName("孙满江"));
    
    Student student2 = new Student("李小红", "li990", "67887678", "北京", "技术部");
    studentService.addStudent(student2);
    
    List<Student> students = studentService.getAllStudents();
    model.addAttribute("students", students);
    
    boolean loginResult = studentService.login("孙满江", "sun990");
    model.addAttribute("loginResult", loginResult);
    
    studentService.deleteStudent(student1.getId());
    Student deletedStudent1 = studentService.getStudentByName("孙满江");
    model.addAttribute("deletedStudent1", deletedStudent1);
    
    int count = studentService.countStudentsByAddress("江苏");
    model.addAttribute("count", count);
    
    return "test";
}
