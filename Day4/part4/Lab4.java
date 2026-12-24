package part4;


public class Lab4 {
    public static void main(String[] args){
        String s= "Ayat";
        String s2="12A";
        /*boolean f=true;
        for(int i=0;i<s.length();i++){
            if(!Character.isLetter(s.charAt(i))){
                f=false;
                break;
            }
        }*/
        boolean res=s.chars().allMatch(Character::isLetter);
        boolean res2=s2.chars().allMatch(Character::isLetter);
        System.out.println(res);
        System.out.println(res2);
    }
}
