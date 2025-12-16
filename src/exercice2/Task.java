package exercice2;

public class Task {
	private static int counter = 0;
	private final int id;
	private String description;
	private int priority;
	private Status status;

	/**
	 * @param description
	 * @param priority
	 * @param status
	 */
	public Task(String description, int priority, Status status) {
		this.id = ++counter;
		this.description = description;
		this.priority = priority;
		this.status = status;
	}

	/**
	 * @param description
	 * @param priority
	 */
	public Task(String description, int priority) {
		this.id = ++counter;
		this.description = description;
		this.priority = priority;
	}

	public int getId() {
		return id;
	}

	public String getDescription() {
		return description;
	}

	public int getPriority() {
		return priority;
	}

	public Status getStatus() {
		return status;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setPriority(int priority) {
		this.priority = priority;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Task [id=" + id + ", description=" + description + ", priority=" + priority + ", status=" + status
				+ "]";
	}

}
