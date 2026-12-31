package umt.stepin.model;

public class Project {
    private int projectId;
    private String projectTitle;
    private String description;
    private String technologies;
    private String projectURL;

    public int getProjectId() { return projectId; }
    public void setProjectId(int projectId) { this.projectId = projectId; }
    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getTechnologies() { return technologies; }
    public void setTechnologies(String technologies) { this.technologies = technologies; }
    public String getProjectURL() { return projectURL; }
    public void setProjectURL(String projectURL) { this.projectURL = projectURL; }
}
