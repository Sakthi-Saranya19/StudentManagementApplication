package docker_demo.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@CrossOrigin
public class StudentController {

	@Autowired
	private StudentRepo repo;
	
	@RequestMapping("/message")
	public String getMessage() {
		return "App started on Kubernetes cluster";
	}
	
	 // CREATE'
    @PostMapping("/create")
    public Student create(@RequestBody Student student) {
    	
        return repo.save(student);
    }
    
	@GetMapping("/getAllStudents")
	public List<Student> getAllStudents() {
		
//		return Arrays.asList(new Student(1,"Arun"),
//				new Student(1,"Sakthi"),
//				new Student(1,"Hani"));
		return repo.findAll();
	}
	
	// READ ONE
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getById(@PathVariable int id) {
        return repo.findById(id)
                   .map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> update(@PathVariable int id, @RequestBody Student newStudent) {
    	
        return repo.findById(id)
                   .map(s -> {
                       s.setName(newStudent.getName());
                       return ResponseEntity.ok(repo.save(s));
                   })
                   .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        return repo.findById(id)
                   .map(s -> {
                       repo.delete(s);
                       return ResponseEntity.noContent().<Void>build();
                   })
                   .orElse(ResponseEntity.notFound().build());
    }
}
