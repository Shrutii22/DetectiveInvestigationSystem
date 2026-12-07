package DetectiveInvestigationSystem;

public class Photograph extends Evidence {
    public Photograph(int evidenceId,String description){
        super(evidenceId, description);
    }

    @Override
    public void displayEvidance(){
        System.out.println("Photograph"+getDescription());
    }
    
}
