/**
 * CS30S/40S   Java   Hildebrandt
 * Lab 8 Question 1 ArrayClass
 * Array manipulations
 * Array methods to complete: output, alternatingSum, reverseArray
 *                              remove, add, addFront, sort, bsearch, isFull
 *                            addCorrect
 * 
 */
import java.io.*;   // for throws IOException
import java.util.*; // for Scanner class

public class ArrayClass
{
    private int[] array;
    private int size;
    private final int MAX = 25;
    
    public ArrayClass() throws IOException
    {
        size = 0;
        array = new int[MAX];
        input();
    }
    
    public void input() throws IOException
    // input some numbers from a file
    // the first number is the number of numbers in the file
    {
        int num;
            
        Scanner inFile = new Scanner(new File("numbers.txt"));
        
        while (inFile.hasNextInt())
        {
            array[size] = inFile.nextInt();
            size++;
        }
    }    
    
    public boolean isFull()
    {
        return size == array.length;
    }       
   
    public void output()
    {
        for (int x = 0; x < size; x++){
              System.out.print(array[x]+ " ");
        }
        System.out.println("\n");
    }
    
    public int alternatingSum()
    // add all number in even locations
    // subtract all numbers in odd locations
    // Example: if array = {1, 2, 3, 4}
    // then sum = 1 - 2 + 3 - 4 = -2
    {
        int total = 0;
        
        for(int x = 0; x < size; x++){
            // even
            if(x % 2 == 0){
                total += array[x];
            }
            // odd
            else{
                total -= array[x];
            }
        }
        
        return total;
    }
    
    public void reverseArray()
    // reverse the numbers in the array without using an additional array
    {
        int temp = 0;
        
        for(int x = 0; x < size / 2; x++){
            temp = array[x];
            
            array[x] = array[size - 1 - x];
            array[size - 1 - x] = temp; // tem
            
        }
    }       
    
        
    public void remove(int num)
    {
        int spot = 0;
        
        // search for num in array
        for(int x = 0; x < size; x++){
            // found position of num in array
            if(array[x] == num){
                spot = x;
                for(int z = spot; z < size-1; z++){
                    array[z] = array[z + 1];
                }
                size--;
            }
        }
        
    }
    
    public void add(int num)
    {
        if(!isFull()){
            array[size] = num;
            size++;
        }
    }
    
    public void addFront(int num)
    // add num to the front.
    // shift other values to the back
    {
        if(!isFull()){
            for(int x = size; x > 0; x--){  
                // moving the array one to the right
                array[x] = array[x-1];
            }
            array[0] = num;
            size++;
        }
    }
    
    public void sort()
    // sorts using a selection sort
    {
        int smallestIndex;
        int temp;
        
        for(int x = 0; x < size - 1; x++){
            smallestIndex = x;
            
            for(int y = x + 1; y < size; y++){
                if(array[y] < array[smallestIndex]){
                    smallestIndex = y;
                }
            }
            
            temp = array[x];    // swap
            array[x] = array[smallestIndex];
            array[smallestIndex] = temp;
        }
    }
    
    public int bsearch(int num)
    // This method searches the array for num using a binary search.  If found, 
    // the index of where num is found is returned.
    // If not found, -1 is returned.
    {
        int lo = 0;
        int hi = size;
        int mid = 0;
        
        while(lo <= hi){
            mid = (hi + lo) / 2;
            
            if(array[mid] == num){
                return mid;
            }
            else if(num > array[mid]){
                lo = mid + 1;
            }
            else{
                hi = mid - 1;
            }
        }
        
        return -1;
    }
    
    public void addCorrect(int num)
    // once array is sorted, add num to the correct spot
    {
        if(isFull()){
            return;
        }
        
        int x = size - 1;
        
        while(x >= 0 && array[x] > num){
            array[x + 1] = array[x];
            x--;
        }
        
        array[x + 1] = num;
        size++;
        
    }
   
    
}//End ArrayClass
