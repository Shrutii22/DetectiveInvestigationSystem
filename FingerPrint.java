package DetectiveInvestigationSystem;

public class FingerPrint extends Evidence {
    public FingerPrint(int evidenceId,String description){
        super(evidenceId, description);
    }
    @Override
    public void displayEvidance(){
        System.out.println("Fingerprint"+getDescription());
    }
}
