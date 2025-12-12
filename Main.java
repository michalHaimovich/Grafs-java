package Grafs;

public class Main {

	public static void main(String[] args) {
		GrafWithArrayList gm=new GrafWithArrayList(6);
		gm.addEdge(2, 5);
		gm.addEdge(3, 2);
		gm.addEdge(0, 1);
		gm.addEdge(0, 2);
		gm.addEdge(3, 1);
		gm.addEdge(3, 4);
		System.out.println(gm.listEdge());
	}

}
