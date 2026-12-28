import java.util.HashMap;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Iterator;

public class WordDictionary  {
    private
    HashMap<Character, SortedSet<String>> wordDictionary;
    
  public WordDictionary(){
   wordDictionary= new HashMap<>();

wordDictionary.put('A', new TreeSet<>(Arrays.asList(
    "Apple", "Amazing", "Adventure", "Ancient", "Achieve"
)));

wordDictionary.put('B', new TreeSet<>(Arrays.asList(
    "Beautiful", "Brave", "Believe", "Bright", "Benefit"
)));

wordDictionary.put('C', new TreeSet<>(Arrays.asList(
    "Courage", "Curious", "Create", "Clever", "Celebrate"
)));

wordDictionary.put('D', new TreeSet<>(Arrays.asList(
    "Discover", "Dream", "Different", "Delight", "Determined"
)));

wordDictionary.put('E', new TreeSet<>(Arrays.asList(
    "Education", "Explore", "Excellent", "Excited", "Effort"
)));

wordDictionary.put('F', new TreeSet<>(Arrays.asList(
    "Freedom", "Fantastic", "Friendly", "Focus", "Fortune"
)));

wordDictionary.put('G', new TreeSet<>(Arrays.asList(
    "Generous", "Gentle", "Growth", "Grateful", "Gather"
)));

wordDictionary.put('H', new TreeSet<>(Arrays.asList(
    "Happiness", "Honest", "Hope", "Helpful", "Harmony"
)));

wordDictionary.put('I', new TreeSet<>(Arrays.asList(
    "Imagine", "Improve", "Important", "Inspire", "Intelligent"
)));

wordDictionary.put('J', new TreeSet<>(Arrays.asList(
    "Journey", "Joyful", "Justice", "Jealous", "Jolly"
)));

wordDictionary.put('K', new TreeSet<>(Arrays.asList(
    "Knowledge", "Kindness", "Keen", "Keep", "Kind"
)));

wordDictionary.put('L', new TreeSet<>(Arrays.asList(
    "Learning", "Lovely", "Liberty", "Loyal", "Laughter"
)));

wordDictionary.put('M', new TreeSet<>(Arrays.asList(
    "Magnificent", "Motivation", "Memory", "Mystery", "Meaning"
)));

wordDictionary.put('N', new TreeSet<>(Arrays.asList(
    "Nature", "Necessary", "Notice", "Noble", "Nourish"
)));

wordDictionary.put('O', new TreeSet<>(Arrays.asList(
    "Opportunity", "Optimistic", "Observe", "Original", "Ordinary"
)));

wordDictionary.put('P', new TreeSet<>(Arrays.asList(
    "Patience", "Peaceful", "Powerful", "Passion", "Protect"
)));

wordDictionary.put('Q', new TreeSet<>(Arrays.asList(
    "Quality", "Question", "Quiet", "Quick"
)));

wordDictionary.put('R', new TreeSet<>(Arrays.asList(
    "Respect", "Reliable", "Remarkable", "Reason", "Recommend"
)));

wordDictionary.put('S', new TreeSet<>(Arrays.asList(
    "Success", "Strength", "Sincere", "Solution", "Surprise"
)));

wordDictionary.put('T', new TreeSet<>(Arrays.asList(
    "Thoughtful", "Talent", "Trust", "Treasure", "Triumph"
)));

wordDictionary.put('U', new TreeSet<>(Arrays.asList(
    "Unique", "Useful", "Understand", "Universe", "Unity"
)));

wordDictionary.put('V', new TreeSet<>(Arrays.asList(
    "Valuable", "Victory", "Volunteer", "Vision", "Vibrant"
)));

wordDictionary.put('W', new TreeSet<>(Arrays.asList(
    "Wisdom", "Wonderful", "Wealth", "Wonder", "Willing"
)));

wordDictionary.put('X', new TreeSet<>(Arrays.asList(
    "X-ray", "Xylophone", "Xenial", "Xeric", "Xenon"
)));

wordDictionary.put('Y', new TreeSet<>(Arrays.asList(
    "Youth", "Yearning", "Yesterday", "Yield", "Young"
)));

wordDictionary.put('Z',new TreeSet<>(Arrays.asList(
    "Zeal", "Zebra", "Zero", "Zone", "Zenith"
)));
// System.out.print(wordDictionary);
   }
   void addWordInDictionary(String word) throws EmptyWordException {
    if (word.equals("")){
        throw new EmptyWordException();
    }
     
    Character firstLetter=word.toUpperCase().charAt(0);
   SortedSet<String>required= wordDictionary.get(firstLetter);
   required.add(word);
   }
   void addWordsInDictionary(ArrayList<String>words){
 
           // Obtain an iterator for the ArrayList
        Iterator<String> it = words.iterator();
        // Iterate through the elements and print each one
        while (it.hasNext()) {
            // Get the next element
            String n = it.next();
            Character firstLetter=n.toUpperCase().charAt(0);
            SortedSet<String>required= wordDictionary.get(firstLetter);
            required.add(n);
        }
   }
  public void printDictionary(){
    // System.out.println(wordDictionary);
        for (Map.Entry<Character,SortedSet<String>> entry :  wordDictionary.entrySet()) {
            System.out.println("The letter in dictionary is: "+entry.getKey() +" ");
            SortedSet<String>words=entry.getValue();
            words.stream().forEach(w->System.out.print(w+" "));
        System.out.println(" ");
        }
   }
   public void printWordsForGivenLetter(Character letter){
   SortedSet<String>words= wordDictionary.get(letter);
   words.stream().forEach(w->System.out.print(w+" "));
   }



}
