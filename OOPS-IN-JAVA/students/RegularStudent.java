package students;
public class RegularStudent extends Students{
    int attend_per;
    String class_room;

    public RegularStudent(int RollNumber,String Name,String Department,char section, int attend_per, String class_room){
        super(RollNumber,Name,Department,section);
        this.attend_per = attend_per;
        this.class_room=class_room;
    }
    public RegularStudent();
    public void submitAssignment(){
        System.out.println("The student have submitted the assignment in Hard copy");
    }
    public void payFee(){
        System.out.println("The student in class room " + class_room + " has Submitted the tution fee + platform fee" );
    }
    public void display(){
        super.display();
        System.out.println("The attendance of the student is "+ attend_per + " the class room is " + class_room);
    }
}