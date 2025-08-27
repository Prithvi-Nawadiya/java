package students;

public class OnlineStudent extends Students {
    String platform;
    String IntSpeed;

    public OnlineStudent(int RollNumber,String Name,String Department,char section,String platform,String IntSpeed){
        super(RollNumber,Name,Department,section);
        this.platform=platform;
        this.IntSpeed=IntSpeed;
    }

    public void payFee(){
        System.out.println("This ");
    }
}
