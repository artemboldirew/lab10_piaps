public class Participation {

	ResearchAssociate researchers;
	Project projects;
	private final int hours;

	public Participation(ResearchAssociate researcher, Project project, int hours) {
		if (researcher == null || project == null || hours <= 0) {
			throw new IllegalArgumentException("Некорректные данные участия");
		}
		this.researchers = researcher;
		this.projects = project;
		this.hours = hours;
	}

	public ResearchAssociate getResearcher() { return researchers; }
	public Project getProject() { return projects; }
	public int getHours() { return hours; }

}
