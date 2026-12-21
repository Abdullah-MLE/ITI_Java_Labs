import java.util.StringTokenizer;


public class MyString {


public static int countOccurrences1(String whole, String part){
        int count = 0;
         String arr[] = whole.split(" ");
         
        for(int i=0; i < arr.length; i++)
        {
          if (arr[i].equals(part) )
            count++;
        }
        
        return count;
  
}


public static int countOccurrences2(String whole, String part){
        int count = 0;
        int index = 0;
        
        while((index = whole.indexOf(part, index)) != -1)
        {
          count ++;
          index = index+ part.length();
          
        }

        return count;
  
}



    public static void main(String[] args) {
        
        
        // 1
        String text = "Hello Hassan Mohamed Ahmed Mostafa Hassan Hassan Hassan";
        String innerText = "Hassan";
      
        System.out.println(countOccurrences1(text, innerText));
        System.out.println(countOccurrences2(text, innerText));
        
        // 2
        String text2 = "ITI develops people and ITI house of developers and ITI for people";
        
        StringTokenizer s1 = new StringTokenizer(text2.replace("ITI", "$"), "$");
        
        while(s1.hasMoreTokens()){
        
          System.out.println(s1.nextToken());
        }
        
        
        String ipAddress = "192.168.1.1";
        String ip[] = ipAddress.split("\\.");
        for(int i = 0; i < ip.length; i++)
        {
          System.out.println(ip[i]);
        
        }
        
        
        
        
        
    }
}

