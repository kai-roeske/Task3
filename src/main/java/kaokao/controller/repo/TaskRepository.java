package kaokao.controller.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import kaokao.model.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>{
	
	// Spring-Data-konforme Methode zum Sortieren nach priority (DESC)
	public List<Task> findAllByOrderByPriorityDesc();
	
}
