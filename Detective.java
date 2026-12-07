package DetectiveInvestigationSystem;

public class Detective extends Person {
    public Detective(String name,int age){
        super(name,age);
    }

    @Override
    public void introduce(){
        System.out.println("i am detective"+getName());
    }
}
