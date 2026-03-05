sealed public class Person permits Employee,Student{
    void displayDetails(){
        System.out.println("Displaying Person Details");
    }
}