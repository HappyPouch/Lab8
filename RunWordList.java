
/**
 * This class is a RunClass for WordList
  */
 
import java.io.*;
import java.util.*; 
public class RunWordList
{
    public static void main() throws IOException
    {
        WordList listOfWords = new WordList();
        Scanner input = new Scanner(System.in);
        
        System.out.println("These are the words");
        listOfWords.print();
        
        System.out.println("Enter a word to count");
        String word2 = input.nextLine();
        int count = listOfWords.countWord(word2);
        System.out.println("The word was found " + count + " times.");
        
        System.out.println("Sorting the words.");
        listOfWords.sort();
        listOfWords.print();
        
        System.out.println("Enter a word to search for");
        String word1 = input.nextLine();
        int index = listOfWords.bsearch(word1);
        if (index != -1)
            System.out.println("The word was found in spot " + index);
        else
            System.out.println("The word was not found");
        
        int count2 = listOfWords.countEndInS();
        System.out.println("The number of words that end is s is " + count2);
        
        String[] words = listOfWords.beginWithTh();
        System.out.println("The following words begin with th");
        for (int x = 0; x < words.length; x++)
            System.out.println(words[x]);
          
        //if you did the bonus - add some code here to print the new array out.
            
        
        }
    }
        