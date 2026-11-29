import java.util.Scanner;

public class Graph {
	private final int INF = 999;
	private int vertexCount;
	private int edgeCount;
	private int adjMat[][];
	public Graph(int vCount) {
		vertexCount = vCount;
		adjMat = new int[vertexCount][vertexCount];
		for(int u = 0 ; u < vertexCount ; u++)
			for(int v = 0 ; v < vertexCount ; v++)
				adjMat[u][v] = INF;
	}
	
	public void accept(Scanner sc) {
		System.out.print("Enter edge count : ");
		edgeCount = sc.nextInt();
		System.out.println("Enter edges (src, dest, wt): ");
		for(int i = 0 ; i < edgeCount ; i++) {
			int src = sc.nextInt();
			int dest = sc.nextInt();
			int wt = sc.nextInt();
			adjMat[src][dest] = wt;
			adjMat[dest][src] = wt;		// comment this line for directed graph
		}
	}
	
	public void print() {
		System.out.println("Graph : ");
		for(int u = 0 ; u < vertexCount ; u++) {
			for(int v = 0 ; v < vertexCount ; v++) {
				System.out.print("\t" + adjMat[u][v]);
			}
			System.out.println("");
		}
	}
	
	public void primsMST(int start) {
		//0. create an array to maintain mst, parents, keys
		boolean mst[] = new boolean[vertexCount];
		int parent[] = new int[vertexCount];
		int key[] = new int[vertexCount];
		for(int i = 0 ; i < vertexCount ; i++) {
			parent[i] = -1;
			key[i] = INF;
			mst[i] = false;
		}
		//0. make key of start vertex 0
		key[start] = 0;
		//1. while all vertices are not added into mst
		int count = 0;
		while(count < vertexCount) {
			//2. find min key vertex which is not added into MST
			int minKey = INF, minKeyVertex = -1;
			for(int i = 0 ; i < vertexCount ; i++) {
				if(!mst[i] &&  key[i] < minKey) {
					minKey = key[i];
					minKeyVertex = i;
				}
			}
			int u = minKeyVertex;
			//3. add min key vertex into MST
			mst[u] = true;
			//4. increase count by one
			count++;
			//5. update keys and parents of adjacents of min key vertex which are not added into MST
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!mst[v] && adjMat[u][v] != INF && adjMat[u][v] < key[v]) {
					key[v] = adjMat[u][v];
					parent[v] = u;
				}
			}
		}
		
		int wt = 0;
		System.out.print("MST : ");
		for(int i = 0 ; i < vertexCount ; i++) {
			System.out.print("(" + parent[i] + "," + i + ") ");
			wt += key[i];
		}
		System.out.println("\nweight = " + wt);
	}

}













