public class UniversityService {

	University university;
	ConsoleMenu menu;

	public UniversityService(University university) {
		if (university == null) throw new IllegalArgumentException("Университет не задан");
		this.university = university;
		university.service = this;
	}

	public University getUniversity() { return university; }

	private boolean filled(String value) { return value != null && !value.trim().isEmpty(); }
	private boolean validEmployee(int ssNo, String name, String email) {
		return ssNo > 0 && filled(name) && filled(email) && university.findEmployee(ssNo) == null;
	}

	public boolean addFaculty(String name) {
		return filled(name) && university.addFaculty(new Faculty(name));
	}

	public boolean addInstitute(String facultyName, String name, String address) {
		Faculty faculty = university.findFaculty(facultyName);
		return faculty != null && filled(name) && filled(address)
				&& university.findInstitute(name) == null && faculty.addInstitute(new Institute(name, address));
	}

	public boolean registerAdministrativeEmployee(int ssNo, String name, String email) {
		return validEmployee(ssNo, name, email)
				&& university.addEmployee(new AdministrativeEmployee(ssNo, name, email));
	}

	public boolean registerResearchAssociate(int ssNo, String name, String email, String fieldOfStudy, String instituteName) {
		Institute institute = university.findInstitute(instituteName);
		if (!validEmployee(ssNo, name, email) || !filled(fieldOfStudy) || institute == null) return false;
		ResearchAssociate researcher = new ResearchAssociate(ssNo, name, email, fieldOfStudy);
		if (!university.addEmployee(researcher)) return false;
		return researcher.addInstitute(institute);
	}

	public boolean registerLecturer(int ssNo, String name, String email, String fieldOfStudy, String instituteName) {
		Institute institute = university.findInstitute(instituteName);
		if (!validEmployee(ssNo, name, email) || !filled(fieldOfStudy) || institute == null) return false;
		Lecturer lecturer = new Lecturer(ssNo, name, email, fieldOfStudy);
		if (!university.addEmployee(lecturer)) return false;
		return lecturer.addInstitute(institute);
	}

	public boolean assignDean(String facultyName, int ssNo) {
		Faculty faculty = university.findFaculty(facultyName);
		Employee employee = university.findEmployee(ssNo);
		if (faculty == null || employee == null || faculty.dean == employee
				|| (employee.headedFaculty != null && employee.headedFaculty != faculty)) return false;
		faculty.setDean(employee);
		return true;
	}

	public boolean attachResearchAssociate(int ssNo, String instituteName) {
		ResearchAssociate researcher = university.findResearchAssociate(ssNo);
		Institute institute = university.findInstitute(instituteName);
		return researcher != null && institute != null && researcher.addInstitute(institute);
	}

	public boolean createProject(String name, java.time.LocalDate start, java.time.LocalDate end) {
		return filled(name) && start != null && end != null && !end.isBefore(start)
				&& university.addProject(new Project(name, start, end));
	}

	public boolean addParticipant(String projectName, int ssNo, int hours) {
		Project project = university.findProject(projectName);
		ResearchAssociate researcher = university.findResearchAssociate(ssNo);
		return project != null && researcher != null && hours > 0 && project.addParticipant(researcher, hours);
	}

	public boolean createCourse(int id, String name, float hours) {
		return id > 0 && filled(name) && Float.isFinite(hours) && hours > 0
				&& university.addCourse(new Course(id, name, hours));
	}

	public boolean assignLecturer(int ssNo, int courseId) {
		Lecturer lecturer = university.findLecturer(ssNo);
		Course course = university.findCourse(courseId);
		return lecturer != null && course != null && lecturer.addCourse(course);
	}

	public String showStructure() {
		return university.describeStructure();
	}

	public String showEmployees() {
		return university.describeEmployees();
	}

	public String showProjects() {
		return university.describeProjects();
	}

	public String showCourses() {
		return university.describeCourses();
	}

}
