package Lab6;

class Main {
    public static void main(String args[]){
        Dictionary dic = new Dictionary();
        System.out.println(dic.add("Aa"));
        System.out.println(dic.add("ab"));
        System.out.println(dic.add("abb"));
        System.out.println(dic.add("abc"));
        System.out.println(dic.add("abbb"));
        
        System.out.println(dic.add("fa"));
        System.out.println(dic.add("fb"));
        System.out.println(dic.add("fbb"));
        System.out.println(dic.add("fbc"));
        System.out.println(dic.add("fbbb"));

        System.out.println(dic.add("ba"));
        System.out.println(dic.add("bb"));
        System.out.println(dic.add("bbb"));
        System.out.println(dic.add("bbc"));
        System.out.println(dic.add("bbbb"));

        // dic.printAllDictionary();

        dic.printWordsOfLetter("adddd");

        // System.out.println(dic);

    }
}
