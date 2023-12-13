@Service
public class StudentService {
    @Autowired
    private StudentDAO studentDAO;
    
    public void addStudent(Student student) {
        studentDAO.addStudent(student);
    }
    
    public void deleteStudent(int id) {
        studentDAO.deleteStudent(id);
    }
    
    public void updateStudent(Student student) {
        studentDAO.updateStudent(student);
    }
    
    public Student getStudentByName(String name) {
        return studentDAO.getStudentByName(name);
    }
    
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }
    
    public int countStudentsByAddress(String address) {
        return studentDAO.countStudentsByAddress(address);
    }
    
    public boolean login(String name, String password) {
        Student student = studentDAO.getStudentByName(name);
        if (student != null && student.getPassword().equals(password)) {
            return true;
        } else {
            return false;
        }
    }
}

@Controller
public class StudentController {
    @Autowired
    private StudentService studentService;
    
    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String register(@ModelAttribute("student") Student student, Model model) {
        studentService.addStudent(student);
        model.addAttribute("message", "注册成功！");
        return "message";
    }
    
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String login(@RequestParam("name") String name, @RequestParam("password") String password, Model model) {
        boolean result = studentService.login(name, password);
        if (result) {
            model.addAttribute("message", "欢迎，" + name + "！");
            return "message";
        } else {
            model.addAttribute("message", "登录失败，请检查用户名和口令！");
            return "message";
        }
    }
    
    @RequestMapping(value = "/students", method = RequestMethod.GET)
    public String students(Model model) {
        List<Student> students = studentService.getAllStudents();
        model.addAttribute("students", students);
        return "students";
    }
    
    @RequestMapping(value = "/count", method = RequestMethod.GET)
    public String count(@RequestParam("address") String address, Model model) {
        int count = studentService.countStudentsByAddress(address);
        model.addAttribute("count", count);
        return "count";
    }
}
