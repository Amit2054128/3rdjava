//Class
public class Human {
    // properties
    public int age;
    public String hair;
    //method
    public void humanAge(){
      age = 40;
      System.out.println(age); 

    }
    public String hair(){
        hair = "black";
        return hair;

    }
    public static void main(String[] args) {

        //object
        Human human = new Human();
        // Human human2 = new Human();
        human.humanAge();
        System.out.println(human.hair());
        // human2.hair();

    }


}
