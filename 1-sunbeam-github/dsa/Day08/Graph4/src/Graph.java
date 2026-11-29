import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Graph {
	static class Adjacent{
		private int vertex;
		private int weight;
		public Adjacent(int v, int w) {
			vertex = v;
			weight = w;
		}
	}
	private int vertexCount;
	private int edgeCount;
	private List<Adjacent> adjList[];
	public Graph(int vCount) {
		vertexCount = vCount;
		adjList = new List[vertexCount];
		for(int i = 0 ; i < vertexCount ; i++)
			adjList[i] = new LinkedList<Adjacent>();
	}
	
	public void accept(Scanner sc) {
		System.out.print("Enter edge count : ");
		edgeCount = sc.nextInt();
		System.out.println("Enter edges (src, dest, wt): ");
		for(int i = 0 ; i < edgeCount ; i++) {
			int src = sc.nextInt();
			int dest = sc.nextInt();
			int wt = sc.nextInt();
			adjList[src].add(new Adjacent(dest, wt));
			adjList[dest].add(new Adjacent(src, wt));		// comment this line for directed graph
		}
	}
	
	public void print() {
		System.out.println("Graph : ");
		for(int u = 0 ; u < vertexCount ; u++) {
			System.out.print(u + " : ");
			for(Adjacent v : adjList[u]) {
				System.out.print(" " + v.vertex + "(" + v.weight + ")");
			}
			System.out.println("");
		}
	}

}













