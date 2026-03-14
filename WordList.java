/**
 * Lab 8  Question 2
 * WordList - input an array of words from a file
 * 
 * complete the following methods:
 *  print()
 *  countWord(String word)
 *  sort()
 *  bsearch(String word)
 *  countEndInS()
 *  beginWithTh()
 */

import java.io.*;
import java.util.*;

public class WordList
{
    private String[] list;
    private int size;
    private final int MAX = 50;
    
    public WordList() throws IOException
    {
        list = new String[MAX];
        Scanner input = new Scanner(new File("povertyWords.txt"));
        size = 0;
        while (input.hasNext())
        {
            list[size] = input.nextLine();
            size++;
        }
    }
    
    public void print()
    // output all words in the list array to the screen
    {
        for(int x = 0; x < size; x++){
            System.out.println(list[x]);
        }
    }
        
    public int countWord(String word)
    // count the number of times word appears in the list
    {
        int count = 0;
        
        for(int x = 0; x < size; x++){
            if(word.equals(list[x])){
                count++;
            }
        }
        return count;
    }
    
    public void sort()
    {
        int smallestIndex;
        String temp;
        
        for(int x = 0; x < size - 1; x++){
            smallestIndex = x;
            
            for(int y = x + 1; y < size; y++){
                if(list[y].compareTo(list[smallestIndex]) < 0){
                    smallestIndex = y;
                }
            }
            
            temp = list[x];
            list[x] = list[smallestIndex];
            list[smallestIndex] = temp;
        }
    }
    
    
    public int bsearch(String word)
    // search for word in the list. If found return the index.
    // otherwise return -1.
    {
        int low = 0;
        int high = size - 1;
        
        while(low <= high){
            int mid = (low + high) / 2;
            
            int result = list[mid].compareTo(word);
            
            if(result == 0 ){
                return mid;
            }
            else if(result < 0){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        
        return -1;
    }
    
    public int countEndInS()
    // count the number of words in list that end with an s
    {
        int count = 0;
        
        for(int x = 0; x < size; x++){
            String word = list[x];
            
            int lastIndex = word.length()-1;
            int lastLetter = word.indexOf("s", lastIndex);
            
            if(lastLetter != -1){
                count++;
            }
        }
        
        
        return count;
    }
    
        
    public String[] beginWithTh()
    // return an array of the words in the list that begins with th
    // the size of the array should be exactly the number of words
    // in the array.
    {
        int count = 0;
        
        for(int x = 0; x < size; x++){
            if(list[x].length() >= 2 && list[x].substring(0,2).equals("th")){
                count++;
            }
        }
        
        // create array of correct size
        String[] thWords = new String[count];
        
        int index = 0;
        
        // store words that begin with "th"
        for(int x = 0; x < size; x++){
            if(list[x].length() >= 2 && list[x].substring(0,2).equals("th")){
                thWords[index] = list[x];
                index++;
            }
        }
        
        return thWords;
    }
}
   