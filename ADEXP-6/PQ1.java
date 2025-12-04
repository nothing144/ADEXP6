
import java.util.*;
public class PQ1 {
	static Scanner sc = new Scanner(System.in);
    static node1 start=null;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		while (true) {
			System.out.println("what do you want to do: ");
			System.out.println("1. create()\r\n"+ "2. display()\r\n"+ "3. insert()\r\n"+"4. search()\r\n"+"5. Delete()\r\n"+"6. print in reverse\r\n"+"7. quit");
			int s = sc.nextInt();
			switch (s) {
			case (1): create(); break;
			case(2): display(); break;
			case (3): insert(); break;
			case(4): search(); break;
			case(5): delete(); break;
			case (6): reverse(start); break;
			case(7):System.out.println("Exiting: "); 
			System.exit(s);
			break;
			default:
				System.out.println("invalid input");
			}
				
		}
		
   
		

	} 
	static void create() {
		System.out.println("How many nodes do you want to create: ");
		
		int n = sc.nextInt();
		node1 last = null;
		node1 p;
		for(int i =0; i<n; i++) {
			p= new node1();
			System.out.println("Enter data for "+(i+1)+" Node");
			p.data=sc.nextInt();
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
	static void search() {
		node1 p = start;
		System.out.println("Enter the data to search: ");
		int Sdata=sc.nextInt();
		int i=1;
		boolean flag=false;
		while(p!=null) {
		   if(p.data==Sdata) {
			   System.out.println("data found at position: "+i);
			   flag=true;
			   break;
		   }
		  
		   p=p.next;
		   i++;
		}
		if(flag==false) {
			System.out.println("Data not found");
		}
	}
	static void display() {
		node1 q=start;
		while(q!=null) {
			System.out.println("data is : "+q.data);
		    q= q.next;
		}
	}
	static void delete() {
		System.out.println("Enter the position to delete: ");
		int pos = sc.nextInt();
		node1 q=start;
		if(pos<1) {
			System.out.println("invalid position");
			return;
		}
		if(pos==1&&start!=null) {
			start=start.next;
			System.out.println("data deleted");
			return;
		}
		
		for(int i=1; i<pos-1; i++) {
			q=q.next;
			if(q==null) {
				System.out.println("invalid position");
				return;
			}
		}
		if(q.next==null) {
			System.out.println("invalid position");
			return;
		}
		
		 node1 p =q;
		 q=q.next;
		 p.next=q.next;
		
	}
	static void insert() {
		System.out.println("Enter the position at which you want to inser: ");
		int n = sc.nextInt();
		node1 p = new node1();
		System.out.println("Enter data for new node: ");
		p.data=sc.nextInt();
		if(n<=0) {
			p.next=start;
			start=p;
		}
		else if(start==null&&n==1) {
			p.next=start;
			start=p;
			return;
		}
		node1 q=start;
		for(int i=1; i<n-1; i++) {
			q= q.next;
		}
		if(q.next==null) {
			q.next=p;
		}
		else {
			p.next=q.next;
			q.next=p;
		}
		System.out.println("Node inserted at position "+n);
		
	}
	static void reverse(node1 p) {
		if(p==null) {
			return;
		}
		
		reverse(p.next);
		System.out.println(p.data); 
		
	}

}
class node1{ 
	int data;
	node1 next;
}
