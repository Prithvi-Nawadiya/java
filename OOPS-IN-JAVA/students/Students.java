package students;

public class Students {
    private String Name;
    public int RollNo;
    protected String Department;
    char section;

    static String CollegeName="KIET";

    public Students(int RollNo, String Name, String Department, char section){
            this.RollNo=RollNo;
            this.Name=Name;
            this.Department=Department;
            this.section=section;

    }
    public Students(){
        this.RollNo=3;
        this.Name="unknown";
        this.Department="AI";
        this.section='C';

    }
    public void display(){
        System.out.println("The Name of the student is" + Name + "\n" + "Roll no :" + RollNo + "\n" + "Department :" + Department + "\n" + "Section : " + section + "\n" + "College : " + CollegeName );
        System.out.println("The department is " + Department + "and section is "+ section);
    }
    public void payFree(){
        System.out.println("The Student have paid the Tution fee");
    }
}
