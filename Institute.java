import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Institute {

	Faculty faculty;
	Collection<ResearchAssociate> researchers = new ArrayList<>();
	private final String name;
	private final String address;

	public Institute(String name, String address) {
		if (name == null || name.trim().isEmpty() || address == null || address.trim().isEmpty()) {
			throw new IllegalArgumentException("Название или адрес кафедры пусты");
		}
		this.name = name.trim();
		this.address = address.trim();
	}

	public String getName() { return name; }
	public String getAddress() { return address; }
	public Faculty getFaculty() { return faculty; }
	public Collection<ResearchAssociate> getResearchers() { return Collections.unmodifiableCollection(researchers); }

	public boolean addResearchAssociate(ResearchAssociate researcher) {
		if (researcher == null || faculty == null || researcher.university != faculty.university
				|| researchers.contains(researcher)) return false;
		researchers.add(researcher);
		researcher.institutes.add(this);
		return true;
	}

}
