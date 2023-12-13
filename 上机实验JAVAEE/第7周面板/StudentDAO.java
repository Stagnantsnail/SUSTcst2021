@Repository
public class StudentDAO {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    public void addStudent(Student student) {
        String sql = "INSERT INTO students(name, password, phone, address, department) VALUES(?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, student.getName(), student.getPassword(), student.getPhone(), student.getAddress(), student.getDepartment());
    }
    
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
    
    public void updateStudent(Student student) {
        String sql = "UPDATE students SET phone = ?, department = ? WHERE name = ?";
        jdbcTemplate.update(sql, student.getPhone(), student.getDepartment(), student.getName());
    }
    
    public Student getStudentByName(String name) {
        String sql = "SELECT * FROM students WHERE name = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{name}, new StudentRowMapper());
    }
    
    public List<Student> getAllStudents() {
        String sql = "SELECT * FROM students";
        return jdbcTemplate.query(sql, new StudentRowMapper());
    }
    
    public int countStudentsByAddress(String address) {
        String sql = "SELECT COUNT(*) FROM students WHERE address = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{address}, Integer.class);
    }
}

class StudentRowMapper implements RowMapper<Student> {
    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student student = new Student();
        student.setId(rs.getInt("id"));
        student.setName(rs.getString("name"));
        student.setPassword(rs.getString("password"));
        student.setPhone(rs.getString("phone"));
        student.setAddress(rs.getString("address"));
        student.setDepartment(rs.getString("department"));
        return student;
    }
}
