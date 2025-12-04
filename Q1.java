class Q1{
   public static void main(String[] args){
        
  }
 static boolean MINPriority(int[] arr){
   for(int i=0; i<arr.length; i++){
    int left= 2*i+1;
    int right=2*i+2;
    if(left<arr.length){
        if(arr[left]<arr[i]){
            return false;
        }
    }
    if(right<arr.length){
        if(arr[right]<arr[i]){
            return false;
        }
    }
   }
  return true;
 }
}