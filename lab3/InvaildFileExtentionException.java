public class InvaildFileExtentionException extends Exception{
    InvaildFileExtentionException(String fileName){
            super("type invalid"+fileName);
    }
    
}
