package DetectiveInvestigationSystem;

public class Statement {
     private String content;
    private Person givenBy;

    public Statement(String content, Person givenBy) {
        this.content = content;
        this.givenBy = givenBy;
    }
    

    public String getContent() {
        return content;
    }

    public Person getGivenBy() {
        return givenBy;
    }

    public void displayStatement() {
        System.out.println(
            givenBy.getName() + ": " + content
        );
    }
}
