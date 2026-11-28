import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleMenu {
	UniversityService service;
	private final Scanner scanner;

	public ConsoleMenu(UniversityService service) {
		this(service, new Scanner(System.in));
	}

	public ConsoleMenu(UniversityService service, Scanner scanner) {
		if (service == null || scanner == null) throw new IllegalArgumentException("Меню не настроено");
		this.service = service;
		this.scanner = scanner;
		service.menu = this;
	}

	private String read(String prompt) {
		System.out.print(prompt + ": ");
		return scanner.hasNextLine() ? scanner.nextLine().trim() : null;
	}

	private Integer readInt(String prompt) {
		String value = read(prompt);
		if (value == null) return null;
		try { return Integer.parseInt(value); }
		catch (NumberFormatException exception) { showMessage("Ошибка: введите целое число."); return null; }
	}

	private Float readFloat(String prompt) {
		String value = read(prompt);
		if (value == null) return null;
		try { return Float.parseFloat(value.replace(',', '.')); }
		catch (NumberFormatException exception) { showMessage("Ошибка: введите число."); return null; }
	}

	private LocalDate readDate(String prompt) {
		String value = read(prompt + " (yyyy-MM-dd)");
		if (value == null) return null;
		try { return LocalDate.parse(value); }
		catch (DateTimeParseException exception) { showMessage("Ошибка: дата должна иметь формат yyyy-MM-dd."); return null; }
	}

	private void result(boolean success) {
		showMessage(success ? "Операция выполнена." : "Операция невозможна: проверьте данные, существование объектов и отсутствие дубликата.");
	}

	public void run() {
		while (true) {
			System.out.println("\nУниверситетская информационная система\n"
					+ "1. Добавить факультет\n2. Добавить кафедру\n3. Зарегистрировать сотрудника\n"
					+ "4. Назначить декана\n5. Прикрепить научного сотрудника к кафедре\n"
					+ "6. Создать научный проект\n7. Добавить сотрудника в проект\n"
					+ "8. Создать учебный курс\n9. Назначить преподавателя на курс\n"
					+ "10. Просмотреть структуру университета\n11. Просмотреть сотрудников\n"
					+ "12. Просмотреть научные проекты\n13. Просмотреть учебные курсы\n0. Выход");
			String choice = read("Выберите пункт");
			if (choice == null || choice.equals("0")) { showMessage("До свидания!"); return; }
			switch (choice) {
				case "1": result(service.addFaculty(read("Название факультета"))); break;
				case "2": result(service.addInstitute(read("Факультет"), read("Название кафедры"), read("Адрес"))); break;
				case "3": registerEmployee(); break;
				case "4": assignDean(); break;
				case "5": attachResearcher(); break;
				case "6": createProject(); break;
				case "7": addParticipant(); break;
				case "8": createCourse(); break;
				case "9": assignLecturer(); break;
				case "10": showMessage(service.showStructure()); break;
				case "11": showMessage(service.showEmployees()); break;
				case "12": showMessage(service.showProjects()); break;
				case "13": showMessage(service.showCourses()); break;
				default: showMessage("Ошибка: такого пункта меню нет.");
			}
		}
	}

	private void registerEmployee() {
		String type = read("Тип (1 — административный, 2 — научный, 3 — преподаватель)");
		if (!"1".equals(type) && !"2".equals(type) && !"3".equals(type)) {
			showMessage("Ошибка: такого типа сотрудника нет."); return;
		}
		Integer ssNo = readInt("Социальный код");
		if (ssNo == null) return;
		String name = read("Имя");
		String email = read("Электронная почта");
		if ("1".equals(type)) {
			result(service.registerAdministrativeEmployee(ssNo, name, email));
		} else {
			String field = read("Область исследований");
			String institute = read("Название кафедры");
			result("2".equals(type)
					? service.registerResearchAssociate(ssNo, name, email, field, institute)
					: service.registerLecturer(ssNo, name, email, field, institute));
		}
	}

	private void assignDean() {
		String faculty = read("Факультет");
		Integer ssNo = readInt("Социальный код сотрудника");
		if (ssNo != null) result(service.assignDean(faculty, ssNo));
	}

	private void attachResearcher() {
		Integer ssNo = readInt("Социальный код научного сотрудника");
		if (ssNo != null) result(service.attachResearchAssociate(ssNo, read("Название кафедры")));
	}

	private void createProject() {
		String name = read("Название проекта");
		LocalDate start = readDate("Дата начала");
		if (start == null) return;
		LocalDate end = readDate("Дата окончания");
		if (end != null) result(service.createProject(name, start, end));
	}

	public void addParticipant() {
		String project = read("Название проекта");
		Integer ssNo = readInt("Социальный код научного сотрудника");
		if (ssNo == null) return;
		Integer hours = readInt("Количество часов");
		if (hours != null) result(service.addParticipant(project, ssNo, hours));
	}

	private void createCourse() {
		Integer id = readInt("Идентификатор курса");
		if (id == null) return;
		String name = read("Название курса");
		Float hours = readFloat("Часов в неделю");
		if (hours != null) result(service.createCourse(id, name, hours));
	}

	public void assignLecturer() {
		Integer ssNo = readInt("Социальный код преподавателя");
		if (ssNo == null) return;
		Integer courseId = readInt("Идентификатор курса");
		if (courseId != null) result(service.assignLecturer(ssNo, courseId));
	}

	public void showMessage(String message) {
		System.out.println(message);
	}
}
