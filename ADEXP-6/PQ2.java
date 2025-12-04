
import java.util.*;
public class PQ2 {
	static node start= null;
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		while (true) {
			System.out.println("what do you want to do: ");
			System.out.println("1. create()\r\n"+ "2. display()\r\n"+ "3. insert()\r\n"+"4. search()\r\n"+"5. Delete()\r\n"+"6. to quit");
			int s = sc.nextInt();
			switch (s) {
			case (1): create(); break;
			case(2): display(); break;
			case (3): insert(); break;
			case(4): search(); break;
			case(5): delete(); break;
			case(6):System.out.println("Exiting: "); 
			System.exit(s);
			break;
			default:
				System.out.println("invalid input");
			}
				
		}
		
		
	}
	static void create() {
		System.out.println("How many nodes do you want to create: ");
		int  n = sc.nextInt();
		node last = null;
		node p;
		for(int i =0; i<n-1; i++) {
			p=new node();
			System.out.println("Enter the data for: "+(i+1)+" node");
			p.data=sc.nextInt();
			if(start==null) {
				start=p;
				last=p;
			}
			else {
				last.next=p;
				p.prev=last;
				last=p;
			}
		}
	}
	static void display() {
		node q=start;
		while(q!=null) {
			System.out.println("data is : "+q.data);
		    q= q.next;
		}
	}
	static void insert() {
		System.out.println("Enter the position where you want to insert: ");
		int pos = sc.nextInt();
		node p = new node();
		System.out.println("Enter the data of new node");
		p.data=sc.nextInt();
		System.out.println();
		if(pos<1) {
			System.out.println("invalid position");
			return;
		}
		if(start==null) {
			System.out.println("Create linked list first");
			return;
		}
		if(pos==1&&start==null) {
			start=p;
			p.next=null;
			p.prev=null;
			return;
			
		}
		if(pos ==1) {
			p.next=start;
			start.prev=p;
			p.prev=null;
			start=p;
			return;
		}
		
		node q=start;
		for(int i =1; i<pos-1; i++) {
			q=q.next;
			if(q==null) {
				System.out.println("invalid position: ");
				return;
			}
		}
		if(q.next==null) {
			q.next=p;
			p.next=null;
			p.prev=q;
			return;
		}
		
		p.next=q.next;
		q.next.prev=p;
		q.next=p;
		p.prev=q;
	}
	static void delete() {
		System.out.println("Enter position to delete: ");
		int pos = sc.nextInt();
		if(pos<1) {
			System.out.println("invalid position");
			return;
		}
		if(start==null) {
			System.out.println("create linked list first");
			return;
		}
		if(pos==1) {
			if(start!=null) {
				start= start.next;
				start.prev=null;
				return;
			}
			else {
				System.out.println("empty linked list");
				return;
			}
		}
		node p=start;
		node q;
		for(int i=0; i<pos-1; i++) {
			p= p.next;
			if(p==null) {
				System.out.println("invalid position");
				return;
			}
		}
		if(p.next==null) {
			System.out.println("Reached End invalid position");
			return;
		}
		q=p;
		p=p.next;
		q.next=p.next;
		q.next.prev=q;
	}
	static void search() {
		node p = start;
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

}
class node{
	node prev;
	int data;
	node next;
}

