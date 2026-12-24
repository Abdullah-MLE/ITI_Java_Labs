
@FunctionalInterface
interface strUtil {

    public boolean hasOnlyAplha(String s);
}

public class Task4 {

    public static void main(String[] args) {
        strUtil str = (String s) -> {
            for (int idx = 0; idx < s.length(); idx++) {
                if (!Character.isLetter(s.charAt(idx))) {
                    return false;
                }
            }
            return true;
        };

        System.out.println(str.hasOnlyAplha("Matouk"));
    }
}
