package leedcode_merge_sorted_array;

public class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
       int[] numSum = new int [m + n];
       int[] nums1NoZero = new int[m];
       int[] nums2NoZero = new int[n];
       int[] sortedNums = new int [m+n];
       int p = 0;
       int q = 0;
	
	   
	   
	   // ta bort nollor i nums1
       for (int i = 0; i < nums1.length; i++) {
    	
    	   if (nums1[i] != 0){
    		   nums1NoZero[p] = nums1[i];
    		  p ++;
    	   }else {
    		  
    	   }   
       }
       // ta bort nollor i nums2
       for (int i = 0; i < nums2.length; i++) {
    	 
    	   if (nums2[i] != 0){
    		   nums2NoZero[q] = nums2[i];
    		  q ++;
    	   }else {
    			   
    	   } 
       }
       

       
       System.arraycopy(nums1NoZero, 0, numSum, 0, m); // borde m och en vara minus1?
       System.arraycopy(nums2NoZero, 0, numSum, m, n);
     
//        detta funkar. genererar osorterad men komplett lista.      

       

       int greatestNum = 0;
       int u =0 ;
   
       
       for (int i = m+n; i > 0; i--) { // kör baklänges 
    	   greatestNum = 0;
    	   for (int y = 0; y < numSum.length; y++) { // loopar igenom numSum för att hitta största siffran och lägga in den längst bak i sorted num
    		   
    		   if (greatestNum < numSum[y]) {
    			   greatestNum = numSum[y];
    			   u = y; //överföra räknaren som håller koll påvilken plats störta nuvarande siffran är på.
    		   } else {
//    			  u = y; //överföra räknaren som håller koll påvilken plats störta nuvarande siffran är på.
    		   }
    	   }   
    	   numSum[u] = 0;
		   sortedNums[i-1] = greatestNum;  
		   greatestNum = 0;	   
       }
             
       
     for (int i = 0; i < sortedNums.length; i++) {
 		System.out.println(sortedNums[i]);
 	}
    
    
    }

    
  
}