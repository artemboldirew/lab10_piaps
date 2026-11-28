public abstract class Employee {
	University university;
	Faculty headedFaculty;
	private final int ssNo;
	private final String name;
	private final String email;
	private static int counter;

	protected Employee(int ssNo, String name, String email) {
		if (ssNo <= 0 || name == null || name.trim().isEmpty()
				|| email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Некорректные данные сотрудника");
		}
		this.ssNo = ssNo;
		this.name = name.trim();
		this.email = email.trim();
	}

	public int getSsNo() { return ssNo; }
	public String getName() { return name; }
	public String getEmail() { return email; }
	public University getUniversity() { return university; }
	public Faculty getHeadedFaculty() { return headedFaculty; }
	public static int getCounter() { return counter; }
	static void registered() { counter++; }
}
