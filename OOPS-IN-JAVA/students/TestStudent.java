package students;

public class TestStudent {
    public static void main(String args[]){
        Students student1=new Students(1,"Rohit","AI",'C');
        Students student2=new Students();
        
        RegularStudent rs = new RegularStudent(1, "Priya", "AI", 'A', 80, "H506");
        rs.display();
        rs.payFee();
        rs.submitAssignment();
    }
}
