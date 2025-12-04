
import java.util.*;
public class TaskLstQ1 {
	static Scanner sc = new Scanner(System.in);
	static node start=null;
	public static void main(String[] args) {
		System.out.println("Enter the size of array: ");
		int size = sc.nextInt();
		int[] arr= new int[size];
		System.out.println("Enter the elements of array: ");
		for(int i=0; i<arr.length; i++) {
			arr[i]=sc.nextInt();
		}
		Arrays.sort(arr);
		create(arr);
		display();
	}
	static void create(int[] arr) {
		node last=null;
		node p;
		for(int i=0; i<arr.length; i++) {
			p=new node();
			p.data=arr[i];
			if(start==null) {
				start=p;
				last=p;
			}
			else {
				last.next=p;
				last=p;
			}
		}	
	}
	static void display() {
		node p = start;
		while(p!=null) {
			System.out.println(p.data);
			p=p.next;
		}
	}

}
class node{
	node next;
	int data;
	
}
