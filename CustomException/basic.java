class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){
        super(msg);
    }
}
public class basic{
    public void check(int age)throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("age is not allowed");
        }
        else{
            System.out.println("Eligible");
        }
    }
    public static void main(String[] args){
basic b1=new basic();
try{
    b1.check(34);
      b1.check(11);
}catch(InvalidAgeException e){
    System.out.println("Error : "+e.getMessage());
}
    }
}