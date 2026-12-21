import java.util.StringTokenizer;


class Test{
public static void main(String args[]){

String s=new String("ITI develops people and ITI house of developers and ITI for people");
String s2=args[0];
String s3=new String(" ");
int count1=0;
int count2=0;
int i=0;

while(i < s.length()) {

    int j = 0;
    int k = i;

    while(k < s.length() && j < s2.length() && s.charAt(k) == s2.charAt(j)) {
        j++;
        k++;
    }

    if(j == s2.length() && (k == s.length() || s.charAt(k) == ' ')) {

        if(i == 0 || s.charAt(i-1) == ' ') {
            count2++;
        }
    }

    while(i < s.length() && s.charAt(i) != ' ') {
        i++;
    }

    i++;
}
System.out.println("Count = " +count2);


//// Second way, Substring 
int j=0;
int k=0;


i = 0;
count2 = 0;

while(i < s.length()) {

    k = i;

    while(k < s.length() && s.charAt(k) != ' ') {
        k++;
    }

    String test = s.substring(i,k);

    if(s2.equals(test)) {
        count2++;
    }

    i = k + 1;
}

System.out.println("Count2 = " +count2);

s=s.replace("ITI","#");
StringTokenizer st = new StringTokenizer(s, "#");
while (st.hasMoreTokens()) {
 System.out.println(st.nextToken());
}

String ip=new String("192.168.1.1");
ip=ip.replace(".","!");
String[] arr=ip.split("!");
for(int z=0;i<arr.length;z++){
System.out.println(arr[z]);
}

for(String x :arr){
System.out.println(x);
}
}



}



