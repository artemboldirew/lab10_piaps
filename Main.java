public class Main {
	public static void main(String[] args) {
		University university = new University("Университет");
		UniversityService service = new UniversityService(university);
		new ConsoleMenu(service).run();
	}
}
