package Grafs;

public class Edge {
	int v1;
	int v2;
	public Edge(int v1,int v2) {
		this.v1=v1;
		this.v2=v2;
	}
	public String toString() {
		return ""+v1+","+v2;
	}
}
