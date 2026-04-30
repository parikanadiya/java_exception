class Student{
    int marks;

    

    public void cal(int marks){
        if(marks<0 || marks>100){
            throw new RuntimeException("Invalid marks");
        }
        else{
            if(marks>80){
                System.out.println("pass");
            }else{
                System.out.println("Fail");
            }
        }
    }
}
public class Try_Catch_Throw2{
    public static void main(String[] args){
        Student s1=new Student();
        try{
            s1.cal(23);
            s1.cal(89);
            s1.cal(45);
            s1.cal(-1);
        }catch(RuntimeException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}