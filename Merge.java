
/**
 * CS30S/40S Arrays Question 3
 * Merge problem
 * Read in 2 sorted integers arrays form a file and merge them into one file.
 * Print each array out before the merge and print the merged array out after merging.
 * 
 * Complete the following 2 methods:  print and merge
 * 
 * Note: you may not combine the arrays and then sort them.  No sorting allowed.
 */

import java.io.*;
import java.util.*;
public class Merge
{
    private static final int MAX = 25;
    
    public static void main() throws IOException
    {
        Scanner input1 = new Scanner(new File("file1.txt"));  // data is sorted.  input into the first array
        Scanner input2 = new Scanner(new File("file2.txt")); // data is sorted. input into the second array
        
        int[] list1 = new int[MAX];
        int[] list2 = new int[MAX];
        int[] list3 = new int[MAX + MAX];
        int size1 = 0;
        int size2 = 0;
        int size3 = 0;
        
        // input first array
        while (input1.hasNextInt())
        {
            list1[size1] = input1.nextInt();
            size1++;
        }
        
        // input second array
        while (input2.hasNextInt())
        {
            list2[size2] = input2.nextInt();
            size2++;
        }
        
        size3 = size1 + size2;  // size of the new array
        
        System.out.println("The contents of the first array: ");
        print(list1, size1);
        
        System.out.println("The contents of the second array: ");
        print(list2, size2);
        list3 = merge(list1, size1, list2, size2);
        
        System.out.println("The contents of the merged array: ");
        print(list3, size3);
    }
    
    public static void print(int[] list, int size)
    // Given an array and the size - output the contents
    {
        for(int x = 0; x < size; x++){
            System.out.println(list[x] + " ");
        }
        System.out.println();
    }
    
    public static int[] merge(int[] listA, int sizeA, int[] listB, int sizeB)
    // Given 2 sorted arrays and their sizes, merge together into one sorted array
    
    {
        int[] listC = new int[sizeA + sizeB];
        
        int a = 0;
        int b = 0;
        int c = 0;
        
        while(a < sizeA && b < sizeB){
            if(listA[a] < listB[b]){
                listC[c] = listA[a];
                a++;
            }
            else{
                listC[c] = listB[b];
                b++;
            }
            c++;
        }
        
        while(a < sizeA){
            listC[c] = listA[a];
            a++;
            c++;
        }
        
        while(b < sizeB){
            listC[c] = listB[b];
            b++;
            c++;
        }
        
        return listC;
    }
}
            