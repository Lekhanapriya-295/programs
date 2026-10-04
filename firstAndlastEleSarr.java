import java.util.Scanner; 
class firstAndlastEleSarr {    
public int[] searchRange(int[] nums, int target) { 
       int first = -1; 
       int last = -1;   
       int left = 0;        
       int right = nums.length - 1;   
     // Find first position      
  while (left <= right) {           
 int mid = left + (right - left) / 2;           
 if (nums[mid] == target) {                
first = mid;               
 right = mid - 1;           
 }           
 else if (nums[mid] < target) {        
        left = mid + 1;          
  }          
  else {           
     right = mid - 1;  
          }      
  }      
  left = 0;   
     right = nums.length - 1;   
     // Find last position      
  while (left <= right) {         
   int mid = left + (right - left) / 2;    
        if (nums[mid] == target) {         
       last = mid;           
     left = mid + 1;         
   }           
 else if (nums[mid] < target) {   
             left = mid + 1;     
       }           
 else {        
        right = mid - 1;       
     }     
   }      
  return new int[]{first, last};   
 }   
 public static void main(String[] args) {    
    Scanner sc = new Scanner(System.in);    
    System.out.print("Enter array size: ");   
     int n = sc.nextInt();    
    int[] nums = new int[n];   
     System.out.println("Enter sorted array elements:");     
   for (int i = 0; i < n; i++) {     
       nums[i] = sc.nextInt();     
   }      
  System.out.print("Enter target: ");    
    int target = sc.nextInt();   
     firstAndlastEleSarr obj = new firstAndlastEleSarr();   
     int[] result = obj.searchRange(nums, target);      
  System.out.println("Starting Position: " + result[0]);   
     System.out.println("Ending Position: " + result[1]);     
   sc.close();    
} 
}