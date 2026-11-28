import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ResearchAssociate extends Employee {

	Collection<Institute> institutes = new ArrayList<>();
	Collection<Participation> participation = new ArrayList<>();
	private final String fieldOfStudy;

	public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email);
		if (fieldOfStudy == null || fieldOfStudy.trim().isEmpty()) {
			throw new IllegalArgumentException("Область исследований пуста");
		}
		this.fieldOfStudy = fieldOfStudy.trim();
	}

	public String getFieldOfStudy() { return fieldOfStudy; }
	public Collection<Institute> getInstitutes() { return Collections.unmodifiableCollection(institutes); }
	public Collection<Participation> getParticipation() { return Collections.unmodifiableCollection(participation); }

	public boolean addInstitute(Institute institute) {
		return institute != null && institute.addResearchAssociate(this);
	}

}
