package Grafs;

import java.util.ArrayList;
import java.util.Iterator;

public class GrafWithArrayList {
	ArrayList<Integer>[] al;
	
	
	
	public GrafWithArrayList(int v) {
		al=new ArrayList[v];
		for (int i = 0; i < v; i++) {
		    al[i] = new ArrayList<Integer>();
		}
	}
	public void addEdge(int v1,int v2) {
		if(al[v1].indexOf(v2)==-1) {
			al[v1].add(v2);
			al[v2].add(v1);
		}
	}
	
	public boolean isEdge(int v1,int v2) {
		return al[v1].indexOf(v2)!=-1;
	}
	
	public ArrayList<Edge> listEdge(){
		ArrayList<Edge> le=new ArrayList<Edge>();
		for (int i = 0; i < al.length; i++) {
			for (int j = 0; j < al[i].size(); j++) {
				le.add(new Edge(i,al[i].get(j)));
			}
		}
		return le;
	}
	public ArrayList<Integer> listNeighbors(int v) {
		ArrayList<Integer> ai=new ArrayList<Integer>();
		for (int i = 0; i < al[v].size(); i++) {
			ai.add(al[v].get(i));
		}
		return ai;
	}
	
	
}
