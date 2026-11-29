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
			//adjMat[dest][src] = wt;		// comment this line for directed graph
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
	
	public void dijkstrasSPT(int start) {
		//0. create an array to maintain spt, dist
		boolean spt[] = new boolean[vertexCount];
		int dist[] = new int[vertexCount];
		for(int i = 0 ; i < vertexCount ; i++) {
			dist[i] = INF;
			spt[i] = false;
		}
		//0. make dist of start vertex 0
		dist[start] = 0;
		//1. while all vertices are not added into spt
		int count = 0;
		while(count < vertexCount) {
			//2. find min dist vertex which is not added into spt
			int minDist = INF, minDistVertex = -1;
			for(int i = 0 ; i < vertexCount ; i++) {
				if(!spt[i] &&  dist[i] < minDist) {
					minDist = dist[i];
					minDistVertex = i;
				}
			}
			int u = minDistVertex;
			//3. add min key vertex into MST
			spt[u] = true;
			//4. increase count by one
			count++;
			//5. update keys and parents of adjacents of min key vertex which are not added into MST
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!spt[v] && adjMat[u][v] != INF && dist[u] + adjMat[u][v] < dist[v]) {
					dist[v] = dist[u] + adjMat[u][v];
				}
			}
		}
		
		System.out.println("Shortest Distances : ");
		for(int i = 0 ; i < vertexCount ; i++)
			System.out.println(start + " -> " + i + "= " + dist[i]);
	}

}













