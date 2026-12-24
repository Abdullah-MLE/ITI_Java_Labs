
public class InvalidAgeException extends RuntimeException{
  
    public InvalidAgeException(int age){
            super("invalid age: "+age);
    }
    
}
