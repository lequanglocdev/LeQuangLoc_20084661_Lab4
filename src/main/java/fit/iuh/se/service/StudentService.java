package fit.iuh.se.service;

import fit.iuh.se.models.Student;
import fit.iuh.se.repository.StudentRepository;

import java.util.List;

public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository studentRepository) {
        this.repository = studentRepository;
    }

    public List<Student> getAllStendents() {
        return repository.findAll();
    }

    public void saveStudent(Student student) {
        repository.save(student);
    }

    public void deleteStudent(Integer id) {
        repository.deleteById(id);
    }

}
