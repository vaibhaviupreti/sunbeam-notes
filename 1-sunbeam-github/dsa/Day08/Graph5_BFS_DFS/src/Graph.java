import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Graph {
	private int vertexCount;
	private int edgeCount;
	private boolean adjMat[][];
	public Graph(int vCount) {
		vertexCount = vCount;
		adjMat = new boolean[vertexCount][vertexCount];
	}
	
	public void accept(Scanner sc) {
		System.out.print("Enter edge count : ");
		edgeCount = sc.nextInt();
		System.out.println("Enter edges (src, dest): ");
		for(int i = 0 ; i < edgeCount ; i++) {
			int src = sc.nextInt();
			int dest = sc.nextInt();
			adjMat[src][dest] = true;
			adjMat[dest][src] = true;		// comment this line for directed graph
		}
	}
	
	public void print() {
		System.out.println("Graph : ");
		for(int u = 0 ; u < vertexCount ; u++) {
			for(int v = 0 ; v < vertexCount ; v++) {
				System.out.print(" " + (adjMat[u][v] ? "1" : "0"));
			}
			System.out.println("");
		}
	}
	
	public void DFSTraversal(int start) {
		//0. create stack to push vertices
		Stack<Integer> st = new Stack<Integer>();
		//0. create array to mark vertices
		boolean marked[] = new boolean[vertexCount];
		//1. push start vertex on stack and mark it
		st.push(start);
		marked[start] = true;
		System.out.print("DFS Traversal : ");
		while(!st.isEmpty()){
			//2. pop vertex from stack
			int u = st.pop();
			//3. print vertex
			System.out.print(" " + u);
			//4. push non marked  adjcents on stack and mark them
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!marked[v] && adjMat[u][v]) {
					st.push(v);
					marked[v] = true;
				}
			}
		}//5. repeat above steps till stack is not empty
		System.out.println("");
	}
	
	public void BFSTraversal(int start) {
		//0. create queue to push vertices
		Queue<Integer> q = new LinkedList<Integer>();
		//0. create array to mark vertices
		boolean marked[] = new boolean[vertexCount];
		//1. push start vertex on queue and mark it
		q.offer(start);
		marked[start] = true;
		System.out.print("BFS Traversal : ");
		while(!q.isEmpty()){
			//2. pop vertex from queue
			int u = q.poll();
			//3. print vertex
			System.out.print(" " + u);
			//4. push non marked  adjcents on queue and mark them
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!marked[v] && adjMat[u][v]) {
					q.offer(v);
					marked[v] = true;
				}
			}
		}//5. repeat above steps till queue is not empty
		System.out.println("");
	}

}













