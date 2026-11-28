import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Lecturer extends ResearchAssociate {

	Collection<Course> courses = new ArrayList<>();

	public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email, fieldOfStudy);
	}

	public Collection<Course> getCourses() { return Collections.unmodifiableCollection(courses); }

	public boolean addCourse(Course course) {
		if (course == null || university == null || course.university != university
				|| courses.contains(course)) return false;
		courses.add(course);
		course.lecturers.add(this);
		return true;
	}

}
