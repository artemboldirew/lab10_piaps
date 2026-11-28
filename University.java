import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class University {

	Collection<Employee> employees = new ArrayList<>();
	Collection<Project> projects = new ArrayList<>();
	Collection<Course> courses = new ArrayList<>();
	Collection<Faculty> faculties = new ArrayList<>();
	UniversityService service;
	private final String name;

	public University(String name) {
		if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Название университета пусто");
		this.name = name.trim();
	}

	public String getName() { return name; }
	public Collection<Employee> getEmployees() { return Collections.unmodifiableCollection(employees); }
	public Collection<Project> getProjects() { return Collections.unmodifiableCollection(projects); }
	public Collection<Course> getCourses() { return Collections.unmodifiableCollection(courses); }
	public Collection<Faculty> getFaculties() { return Collections.unmodifiableCollection(faculties); }

	public boolean addFaculty(Faculty faculty) {
		if (faculty == null || faculty.university != null || findFaculty(faculty.getName()) != null) return false;
		faculties.add(faculty);
		faculty.university = this;
		return true;
	}

	public boolean addEmployee(Employee employee) {
		if (employee == null || employee.university != null || findEmployee(employee.getSsNo()) != null) return false;
		employees.add(employee);
		employee.university = this;
		Employee.registered();
		return true;
	}

	public boolean addProject(Project project) {
		if (project == null || project.university != null || findProject(project.getName()) != null) return false;
		projects.add(project);
		project.university = this;
		return true;
	}

	public boolean addCourse(Course course) {
		if (course == null || course.university != null || findCourse(course.getId()) != null) return false;
		courses.add(course);
		course.university = this;
		return true;
	}

	public Faculty findFaculty(String name) {
		if (name == null) return null;
		for (Faculty faculty : faculties) if (faculty.getName().equalsIgnoreCase(name.trim())) return faculty;
		return null;
	}

	public Institute findInstitute(String name) {
		if (name == null) return null;
		for (Faculty faculty : faculties) {
			for (Institute institute : faculty.institutes) {
				if (institute.getName().equalsIgnoreCase(name.trim())) return institute;
			}
		}
		return null;
	}

	public Employee findEmployee(int ssNo) {
		for (Employee employee : employees) if (employee.getSsNo() == ssNo) return employee;
		return null;
	}

	public ResearchAssociate findResearchAssociate(int ssNo) {
		Employee employee = findEmployee(ssNo);
		return employee instanceof ResearchAssociate ? (ResearchAssociate) employee : null;
	}

	public Lecturer findLecturer(int ssNo) {
		Employee employee = findEmployee(ssNo);
		return employee instanceof Lecturer ? (Lecturer) employee : null;
	}

	public Project findProject(String name) {
		if (name == null) return null;
		for (Project project : projects) if (project.getName().equalsIgnoreCase(name.trim())) return project;
		return null;
	}

	public Course findCourse(int id) {
		for (Course course : courses) if (course.getId() == id) return course;
		return null;
	}

	public int getEmployeeCount() {
		return employees.size();
	}

	public String describeStructure() {
		StringBuilder text = new StringBuilder("Университет: ").append(name);
		if (faculties.isEmpty()) return text.append("\nФакультетов пока нет.").toString();
		for (Faculty faculty : faculties) {
			text.append("\nФакультет: ").append(faculty.getName());
			text.append("; декан: ").append(faculty.dean == null ? "не назначен" : faculty.dean.getName());
			if (faculty.institutes.isEmpty()) text.append("\n  Кафедр пока нет.");
			for (Institute institute : faculty.institutes) {
				text.append("\n  Кафедра: ").append(institute.getName()).append("; адрес: ").append(institute.getAddress());
				text.append("; научных сотрудников: ").append(institute.researchers.size());
			}
		}
		return text.toString();
	}

	public String describeEmployees() {
		StringBuilder text = new StringBuilder("Сотрудники (всего: ").append(getEmployeeCount()).append("):");
		if (employees.isEmpty()) return text.append("\nСотрудников пока нет.").toString();
		for (Employee employee : employees) {
			String type = employee instanceof Lecturer ? "преподаватель"
					: employee instanceof ResearchAssociate ? "научный сотрудник" : "административный сотрудник";
			text.append("\n").append(employee.getSsNo()).append(" — ").append(employee.getName())
					.append("; ").append(type).append("; ").append(employee.getEmail());
			if (employee instanceof ResearchAssociate) {
				ResearchAssociate researcher = (ResearchAssociate) employee;
				text.append("; область: ").append(researcher.getFieldOfStudy()).append("; кафедры: ");
				for (Institute institute : researcher.institutes) text.append(institute.getName()).append(" ");
			}
			if (employee.headedFaculty != null) text.append("; декан: ").append(employee.headedFaculty.getName());
		}
		return text.toString();
	}

	public String describeProjects() {
		StringBuilder text = new StringBuilder("Научные проекты:");
		if (projects.isEmpty()) return text.append("\nПроектов пока нет.").toString();
		for (Project project : projects) {
			text.append("\n").append(project.getName()).append(" (").append(project.getStart())
					.append(" — ").append(project.getEnd()).append(")");
			if (project.participation.isEmpty()) text.append("; участников пока нет");
			for (Participation entry : project.participation) {
				text.append("\n  ").append(entry.getResearcher().getName()).append(" (код ")
						.append(entry.getResearcher().getSsNo()).append("): ").append(entry.getHours()).append(" ч.");
			}
		}
		return text.toString();
	}

	public String describeCourses() {
		StringBuilder text = new StringBuilder("Учебные курсы:");
		if (courses.isEmpty()) return text.append("\nКурсов пока нет.").toString();
		for (Course course : courses) {
			text.append("\n").append(course.getId()).append(" — ").append(course.getName())
					.append("; часов в неделю: ").append(course.getHours()).append("; преподаватели: ");
			if (course.lecturers.isEmpty()) text.append("не назначены");
			for (Lecturer lecturer : course.lecturers) text.append(lecturer.getName()).append(" (код ")
						.append(lecturer.getSsNo()).append(") ");
		}
		return text.toString();
	}

}
