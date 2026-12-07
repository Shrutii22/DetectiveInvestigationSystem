package DetectiveInvestigationSystem;

public abstract class Evidence {
    private int evidenceId;
    private String description;

    public Evidence(int evidenceId,String description){
        this.evidenceId=evidenceId;
        this.description=description;
    }
      public int getEvidenceId() {
        return evidenceId;
    }

    public String getDescription() {
        return description;
    }

    public abstract void displayEvidance();

}
