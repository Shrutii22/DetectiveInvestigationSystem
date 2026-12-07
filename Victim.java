package DetectiveInvestigationSystem;

public class Victim extends Person {
    public Victim(String name,int age){
        super(name,age);
    }

    @Override
    public void introduce(){
        System.out.println("I am the victim. my name is"+getName());
    }
}
