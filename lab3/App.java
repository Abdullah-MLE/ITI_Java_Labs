public class App {
    
    public static void main(String[] args) {
        User user =new User();
        try{
            user.enterchildage(10);

        }catch(InvalidAgeException e){
                System.out.println("errror in childs age");
                 e.printStackTrace();
        }
        try{
            user.enterparentage(-1);

        }catch(InvalidAgeException e){
                System.out.println("errror in parent age");
                 e.printStackTrace();
        }
        try{
            user.enteruserage(103);

        }catch(InvalidAgeException e){
                System.out.println("errror in User age");
                e.printStackTrace();
        }
          System.out.println("enter file :");
          try{
                   user.insertFile("new.csv");
          }catch(InvaildFileExtentionException e){
                 e.printStackTrace();

          }
             System.out.println("enter file :");
          try{
                   user.insertFile("new.cv");
          }catch(InvaildFileExtentionException e){
                 e.printStackTrace();

          }
       
        
    }
    
}
