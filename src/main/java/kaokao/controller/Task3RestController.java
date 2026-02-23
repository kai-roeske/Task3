package kaokao.controller;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.inject.Inject;
import kaokao.controller.business.TaskService;
import kaokao.model.Task;
import kaokao.model.Task.Priority;

@RestController
@RequestMapping("/tasks")
@Scope("singleton")
public class Task3RestController {

	private TaskService taskService;
	
	@Inject
	public Task3RestController(TaskService taskService) {
		super();
		this.taskService = taskService;
	}

	@GetMapping("/all")
	public List<Task> getTasks(){
		System.out.println("/task/all : Task3RestController.getTasks aufgerufen");
		return List.of(new Task(1L, Priority.SO_MIDDEL, "Der Spezielle"), 
				new Task(2L, Priority.TOTAL_HOCH, "Der zweite Spezielle"),
				new Task(3L, Priority.GERING, "Der dritte Spezielle"));
	}

}
