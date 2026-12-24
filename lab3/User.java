public class User {
    int pAge;
    int uAge;
    int cAge;
    public void  enteruserage(int age) {
        if(age<0||age>100){
            throw new InvalidAgeException(age);
        }
        uAge=age;

    }
      public void  enterparentage(int age) throws InvalidAgeException{
           if(age<0||age>100){
            throw new InvalidAgeException(age);
        }
          pAge=age;

    }
      public void  enterchildage(int age)throws InvalidAgeException{
           if(age<0||age>100){
            throw new InvalidAgeException(age);
        }
          cAge=age;

         

    }
     public void  insertFile(String fileName)throws InvaildFileExtentionException{
        
            if(!fileName.endsWith(".csv")){
                throw new InvaildFileExtentionException(fileName);
            }
            System.out.println("opening file"+fileName);
         

    }

   
  

}