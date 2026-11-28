import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Faculty {

	University university;
	Employee dean;
	Collection<Institute> institutes = new ArrayList<>();
	private final String name;

	public Faculty(String name) {
		if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Название факультета пусто");
		this.name = name.trim();
	}

	public String getName() { return name; }
	public University getUniversity() { return university; }
	public Employee getDean() { return dean; }
	public Collection<Institute> getInstitutes() { return Collections.unmodifiableCollection(institutes); }

	public void setDean(Employee dean) {
		if (dean == null || university == null || dean.university != university
				|| (dean.headedFaculty != null && dean.headedFaculty != this)) {
			throw new IllegalArgumentException("Сотрудник не может быть назначен деканом");
		}
		if (this.dean != null && this.dean != dean) this.dean.headedFaculty = null;
		this.dean = dean;
		dean.headedFaculty = this;
	}

	public boolean addInstitute(Institute institute) {
		if (institute == null || university == null || institute.faculty != null
				|| university.findInstitute(institute.getName()) != null) return false;
		institutes.add(institute);
		institute.faculty = this;
		return true;
	}

}
