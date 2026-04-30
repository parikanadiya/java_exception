class Login{
    String username;
    String pass;

    public Login(String username,String pass){
        this.username=username;
        this.pass=pass;

    }
    public void check(){
        if(username.equals("")||pass.equals("")){
            throw new RuntimeException("username or password field is empty");

        }

        if(!username.equals("admin")||!pass.equals("1234")){
          throw new RuntimeException("entered username or password is incorrect");   
        }
        System.out.println("login successful");
    }

}   
public class Try_Catch_Throw3{
    public static void main(String[] args){
        Login l1=new Login("admin","1234");
        Login l2=new Login("","1234");
        Login l3=new Login("","");
        try{
            l1.check();
            l2.check();
            l3.check();
        }catch(RuntimeException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}