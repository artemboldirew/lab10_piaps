import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Project {

	Collection<Participation> participation = new ArrayList<>();
	University university;
	private final String name;
	private final LocalDate start;
	private final LocalDate end;

	public Project(String name, LocalDate start, LocalDate end) {
		if (name == null || name.trim().isEmpty() || start == null || end == null || end.isBefore(start)) {
			throw new IllegalArgumentException("Некорректные данные проекта");
		}
		this.name = name.trim();
		this.start = start;
		this.end = end;
	}

	public String getName() { return name; }
	public LocalDate getStart() { return start; }
	public LocalDate getEnd() { return end; }
	public University getUniversity() { return university; }
	public Collection<Participation> getParticipation() { return Collections.unmodifiableCollection(participation); }

	public boolean addParticipant(ResearchAssociate researcher, int hours) {
		if (researcher == null || hours <= 0 || university == null || researcher.university != university) return false;
		for (Participation entry : participation) {
			if (entry.getResearcher() == researcher) return false;
		}
		Participation entry = new Participation(researcher, this, hours);
		participation.add(entry);
		researcher.participation.add(entry);
		return true;
	}

}
