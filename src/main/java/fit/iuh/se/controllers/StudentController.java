package fit.iuh.se.controllers;

import fit.iuh.se.models.Student;
import fit.iuh.se.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", repository.findAll());
        return "students";
    }

    // FORM ADD
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    // SAVE
    @PostMapping("/save")
    public String save(Student student) {
        repository.save(student);
        return "redirect:/students";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        repository.deleteById(id);
        return "redirect:/students";
    }
}
