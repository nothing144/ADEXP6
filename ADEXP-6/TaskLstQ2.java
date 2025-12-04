
class node{
	node next;
	int data;
}
public class TaskLstQ2 {
	
	public static void main(String[] args) {
		
		int[][] arr = {
			    {0, 1, 0, 0, 1},
			    {1, 0, 1, 1, 0},
			    {0, 1, 0, 0, 0},
			    {0, 1, 0, 0, 1},
			    {1, 0, 0, 1, 0}
			};
		System.out.println("before adding new edge: ");
       
       node[] newlist=matrix(arr);
       System.out.println("after adding new edge: ");
       addEdge(newlist,2,3);
       for(int i =0; i<arr.length; i++) {
			System.out.print(i + " → ");

           node q = newlist[i];
           while (q != null) {
               System.out.print(q.data + " ");
               q = q.next;
           }

           System.out.println();
		} 
		
		
	}
	static void addEdge(node[] adjList, int u, int v) {

	    // Add v to u's list
	    node p = new node();
	    p.data = v;
	    p.next = null;

	    if (adjList[u] == null) {
	        adjList[u] = p;
	    } else {
	        node temp = adjList[u];
	        while (temp.next != null) temp = temp.next;
	        temp.next = p;
	    }

	    // Add u to v's list (undirected graph)
	    node q = new node();
	    q.data = u;
	    q.next = null;

	    if (adjList[v] == null) {
	        adjList[v] = q;
	    } else {
	        node temp2 = adjList[v];
	        while (temp2.next != null) temp2 = temp2.next;
	        temp2.next = q;
	    }
	}

	
	static node[] matrix(int[][] arr) {
		node[] adjlist=new node[arr.length];
		node last=null;
		for(int i=0; i<arr[0].length; i++) {
			for(int j=0; j<arr.length; j++) {
				if(arr[i][j]==1) {
					node p=new node();
					p.data=j;
					if(adjlist[i]==null) {
						adjlist[i]=p;
						last=p;
					}
					else {
						last.next=p;
						last=p;
					}
				}				
			}		
		}
		
		for(int i =0; i<arr.length; i++) {
			System.out.print(i + " → ");

            node q = adjlist[i];
            while (q != null) {
                System.out.print(q.data + " ");
                q = q.next;
            }

            System.out.println();
		} 
		return adjlist;
	}
	
}
