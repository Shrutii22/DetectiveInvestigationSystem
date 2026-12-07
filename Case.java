package DetectiveInvestigationSystem;
import java.util.ArrayList;
import java.util.List;
public class Case{
private int caseId;
private String title;
private String status;
private Detective detective;
private List<Suspect> suspects;
private List<Witness> witnesses;
private List<Evidence> evidenceList;
private List<Statement> statements;
  public Case(int caseId,String title,String status,Detective detective){
     if(caseId<=0){
      throw new InvalidCaseStatusException("case id must be greater than 0");

     }
     if(title==null||title.isBlank()){
      throw new InvalidCaseStatusException("case title cannot be blank");
     }
       this.caseId=caseId;
       this.title=title;
        setStatus(status);
        this.detective=detective;
        this.suspects = new ArrayList<>();
        this.witnesses=new ArrayList<>();
        this.evidenceList = new ArrayList<>();
        this.statements = new ArrayList<>();
       
   }
     public void setStatus(String status){
        if(status.equals("OPEN")||status.equals("Under Investigation")||status.equals("Solved")){
            this.status=status;
        }
        else{
            throw new InvalidCaseStatusException("invalid status"+status);
        }


     }
  public int getCaseId(){
    return caseId;

  }
  public String getTitle(){
    return title;
  }
  public String getStatus(){
    return status;
  }

  public Detective getDetective(){
    return detective;
  }
  public void addSuspect(Suspect suspect) {
    suspects.add(suspect);
}
public List<Suspect> getSuspects() {
    return suspects;
} 
public void addWitness(Witness witness){
  witnesses.add(witness);
}
public List<Witness> getWitnesses() {
    return witnesses;
}
public void addEvidence(Evidence evidence) {
    evidenceList.add(evidence);
}
public void createAndAddEvidence(
        String type,
        int id,
        String description) {

    Evidence evidence =
        EvidenceFactory.createEvidence(type, id, description);

    evidenceList.add(evidence);
}
public List<Evidence> getEvidenceList() {
    return evidenceList;
}

public void addStatement(Statement statement) {
    statements.add(statement);
}

public List<Statement> getStatements() {
    return statements;
}
public void displayCaseSummary() {

    System.out.println("===== CASE SUMMARY =====");

    System.out.println("Case ID: " + caseId);
    System.out.println("Title: " + title);
    System.out.println("Status: " + status);

    System.out.println("\nDetective:");
    detective.introduce();

    System.out.println("\nSuspects:");
    for (Suspect s : suspects) {
        s.introduce();
    }

    System.out.println("\nWitnesses:");
    for (Witness w : witnesses) {
        w.introduce();
    }

    System.out.println("\nEvidence:");
    for (Evidence e : evidenceList) {
        e.displayEvidance();
    }

    System.out.println("\nStatements:");
    for (Statement s : statements) {
        s.displayStatement();
    }
}
public void startInvestigation() throws InvalidCaseStatusException {
    if (!status.equalsIgnoreCase("OPEN")) {
        throw new InvalidCaseStatusException(
            "Case must be OPEN before investigation can start."
        );
    }

    status = "UNDER_INVESTIGATION";
}
public void solveCase() throws InvalidCaseStatusException {
    if (!status.equalsIgnoreCase("UNDER_INVESTIGATION")) {
        throw new InvalidCaseStatusException(
            "Only a case under investigation can be solved."
        );
    }

    status = "SOLVED";
}
public void closeCase() throws InvalidCaseStatusException {
    if (!status.equalsIgnoreCase("SOLVED")) {
        throw new InvalidCaseStatusException(
            "Only a solved case can be closed."
        );
    }

    status = "CLOSED";
}
}