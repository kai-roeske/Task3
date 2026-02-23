package kaokao.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private Priority priority;
	private String name;
	
	public Task() {super();}
	
	public Task(Long id, Priority priority, String name) {
		super();
		this.id = id;
		this.priority = priority;
		this.name = name;
	}
	
	public Long getId() {
		return id;
	}

	public Priority getPriority() {
		return priority;
	}

	public String getName() {
		return name;
	}

	public static enum Priority{
		TOTAL_HOCH (20), SO_MIDDEL(10), GERING(1), WEIß_NICH(0);

		private int numeric;

		Priority(int numeric) {
			this.numeric = numeric;
		}

		public int getNumeric() {
			return numeric;
		}
	}

	@Override
	public String toString() {
		return "Task [id=" + id + ", priority=" + priority + ", name=" + name + "]";
	}
}