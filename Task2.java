import java.util.*;
public class Task2 {
	public static void main(String Args[]) {
		String sent = "ITI developes people and ITI house of developers and ITI for pople";
		String temp = sent.replace("ITI", "$");
		StringTokenizer st = new StringTokenizer(temp, "$");
		while(st.hasMoreTokens()){
			String tokenized = st.nextToken().trim();
            System.out.println(tokenized);
		}
	}
}