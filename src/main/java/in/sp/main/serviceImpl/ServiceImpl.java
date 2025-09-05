package in.sp.main.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entity.Student;
import in.sp.main.repository.Studentrepository;
import in.sp.main.service.StudentService;

@Service
public class ServiceImpl implements StudentService{
	
	@Autowired
	Studentrepository studentrepository;

	@Override
	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		List<Student> list=studentrepository.findAll();
		return list;
	}

	@Override
	public Student saveStudent(Student student) {
		// TODO Auto-generated method stub
		return studentrepository.save(student);
	}

	@Override
	public Student getById(int id) {
		// TODO Auto-generated method stub
		return studentrepository.findById(id).get();
	}

	@Override
	public void deleteById(int id) {
		
		studentrepository.deleteById(id);

      
	}

}
