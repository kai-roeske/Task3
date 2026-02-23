package kaokao.controller.business;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.inject.Inject;
import kaokao.controller.repo.TaskRepository;
import kaokao.model.Task;

@Service
public class TaskService {

	private final TaskRepository taskRepo;

	@Inject
	//@Autowired // Autowired ist Spring für Inject
	public TaskService(TaskRepository taskRepo) {
		super();
		this.taskRepo = taskRepo;
	}
	
	public List<Task> getTasks(){
		System.out.println("TaskService.getTasks aufgerufen");
		return taskRepo.findAll();
	}
}