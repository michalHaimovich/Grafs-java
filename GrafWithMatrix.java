package Grafs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GrafWithMatrix {
	private int[][] mat;
	
	public GrafWithMatrix(int v) {
		mat=new int[v][v];
	}
	
	public void addEdge(int v1,int v2) {
		mat[v1][v2]=1;
		mat[v2][v1]=1;
	}
	public boolean isEdge(int v1,int v2) {
		return mat[v1][v2]==1;
	}
	
	public ArrayList<Edge> listEdge(){
		ArrayList<Edge> ls=new ArrayList<Edge>();
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat.length; j++) {
				if(mat[i][j]==1)
					ls.add(new Edge(i, j));
			}
		}
		return ls;
	}
	
	public ArrayList<Integer> listNeigbors(int v) {
		ArrayList<Integer> ls = new ArrayList<Integer>();
		for (int i = 0; i < mat.length; i++) {
			if(mat[v][i]==1)
				ls.add(i);
		}
		return ls;
		
	}
	
}
