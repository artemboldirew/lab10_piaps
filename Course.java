import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Course {

	University university;
	Collection<Lecturer> lecturers = new ArrayList<>();
	private final int id;
	private final String name;
	private final float hours;

	public Course(int id, String name, float hours) {
		if (id <= 0 || name == null || name.trim().isEmpty() || !Float.isFinite(hours) || hours <= 0) {
			throw new IllegalArgumentException("Некорректные данные курса");
		}
		this.id = id;
		this.name = name.trim();
		this.hours = hours;
	}

	public int getId() { return id; }
	public String getName() { return name; }
	public float getHours() { return hours; }
	public University getUniversity() { return university; }
	public Collection<Lecturer> getLecturers() { return Collections.unmodifiableCollection(lecturers); }

}
