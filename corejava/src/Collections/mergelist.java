package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class mergelist {

	private static final List<Integer> Connections = null;

	public static void main(String[] args) {
	List<Integer>list1=new ArrayList <Integer>();
	
	list1.add(10);
	list1.add(20);
	list1.add(30);
	List<Integer> list2=new ArrayList<Integer>();
	list2.add(40);
	list2.add(50);
	list2.add(60);
	list2.add(70);
	ArrayList<Integer>merged=new ArrayList<Integer>();

	merged.addAll(list1);
	merged.addAll(list2);
	Collections.sort(merged);
	System.out.println(merged);
	}

}
