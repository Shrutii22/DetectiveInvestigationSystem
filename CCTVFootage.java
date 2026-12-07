package DetectiveInvestigationSystem;

public class CCTVFootage extends Evidence {
      public CCTVFootage(int evidenceId, String description) {
        super(evidenceId, description);
    }

    @Override
    public void displayEvidance() {
        System.out.println(
            "CCTV Footage: " + getDescription()
        );
    }
}
