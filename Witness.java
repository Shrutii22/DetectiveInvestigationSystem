package DetectiveInvestigationSystem;

public class Witness extends Person {
    public  Witness(String name,int age){
        super(name,age);
    }
    @Override
    public void introduce(){
        System.out.println("I am a witness . my name is "+getName());
    }
}
