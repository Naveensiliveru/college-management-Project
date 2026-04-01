package in.naveenit.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.annotation.web.oauth2.resourceserver.JwtDsl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.naveenit.dto.StudentRegisterDto;
import in.naveenit.entity.Student;
import in.naveenit.repo.AdminRepo;
import in.naveenit.repo.FacultyRepo;
import in.naveenit.repo.StudentRepo;

@Service
public class StudentService {

    @Autowired
    private StudentRepo srepo;

    @Autowired
    private FacultyRepo frepo;

    @Autowired
    private AdminRepo arepo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtDsl jwtUtil;

    public Map<String, Object> registerStudent(StudentRegisterDto dto) {

        // ✅ Email check
        if (srepo.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // ✅ Create entity
        Student s = new Student();
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setPhone(dto.getPhone());
        s.setPassword(encoder.encode(dto.getPassword()));
        s.setBranch(dto.getBranch());
        s.setEnrollmentYear(dto.getEnrollment_year()); // 👈 important fix

        // ✅ Save
        srepo.save(s);

        // ✅ Response
        return Map.of(
                "id", s.getId(),
                "name", s.getName(),
                "email", s.getEmail(),
                "role", "STUDENT",
                "message", "Registration successful. Please login."
        );
    }
}