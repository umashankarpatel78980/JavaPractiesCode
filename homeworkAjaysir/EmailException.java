package homeworkAjaysir;
import java.util.Scanner;
public class EmailException {
    int dot=0;
    int atTheRate=0;
    boolean isValidDomain=false;
    for(int i=0;i<Email.length;i++){
        if(Email.charAt(i)=='.'){
            dot++;
        }
        if(Email.charAt(i)=='@'){
            atTheRate++;
        }
        String[] validDomains = {"in", "com", "net", "biz"};
        for(int i=0;i<validDomains.length;i++){
            if(Email.endsWith(validDomains[i])){
                isValidDomain=true;
            }
        }
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your email:");
        String Email=sc.nextLine();
        if(dot==1&&atTheRate==1&&isValidDomain==true){
            throw new DotException("Valid email address");
        }
        else{ 
            System.out.println("Invalid @ usage");
           System.out.println("Invalid Dot usage");
           System.out.println("Invalid Domain");
           
        }

    }
}
class DotException{
  public DotException(String msg){
    super(msg);
  }
}
class AtTheRateException{
    public AtTheRateException(String msg){
        super(msg);
      }
}
class DomainException{
    public DomainException(String msg){
        super(msg);
      }
}