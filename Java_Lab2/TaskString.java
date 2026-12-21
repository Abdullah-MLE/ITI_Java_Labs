import java.util.StringTokenizer;

public class TaskString{
public static int  countOccuranceWay1(String sentence,String word){
int res=0;
String senArr[]=sentence.split(" ");
for(int i=0;i<senArr.length;i++){
if(senArr[i].equals( word)){
    res++;
}
}
return res;
}
public static int countOccuranceWay2(String sentence,String word){
int res=0;

for(int i=0;i<sentence.length();i++){

    int j=i;
    int wi=0;
    boolean notTheWord=true;
while(j<sentence.length()&&wi<word.length()&&sentence.charAt(j)!=' '){
if(sentence.charAt(j)!=word.charAt(wi))
{
    notTheWord=false;
}
j++;
wi++;
}
i=j;
if(notTheWord==true)
    res++;

}
return res;
}
static public void main(String args[]){
String sentence="ITI developers and ITI house of developers and ITI for people";
StringTokenizer st = new StringTokenizer(sentence, " ");
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
String word="ITI";
int countiti=countOccuranceWay2(sentence, word);
int countiti2=countOccuranceWay1(sentence, word);
System.out.println("the count of iti in the sentence is :"+countiti);
System.out.println("the count of iti in the sentence is with way2 :"+countiti2);


}



}