package DetectiveInvestigationSystem;

public class Suspect extends Person {
      public Suspect(String name, int age){
        super(name,age);
      }
      @Override
      public void introduce(){
        System.out.println("I am a suspect. my name is"+getName());
      }
      
    }
