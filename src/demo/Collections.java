package demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Collections {
	public static void main(String[] args) {

		int[] s = new int[5];
		s[0] = 1;
		s[1] = 2;
		s[2] = 4;
		s[3] = 6;
		s[4] = 8;
		System.out.println(Arrays.toString(s));
		List<String> n = new ArrayList<String>();
		n.add("Apple");
		n.add("Orange");
		n.add("Banana");
		n.add("Grapes");
		n.add("Pear");
		List<String> n1 = new ArrayList<String>();
		n1.add("bat");
		n1.add("Orange");
		n1.add("Ball");
		System.out.println(n);
		System.out.println(n.size());
		n.remove("Banana");
		n.add(2,"green apple");
		System.out.println(n.addAll(n));
		System.out.println(n.get(4));
		System.out.println(n.set(1, "mango"));
		System.out.println(n.contains(s));
		System.out.println(n.indexOf("Pear"));
		System.out.println(n.lastIndexOf("Pear"));
		//n.remove(1);
		System.out.println(n);
		System.out.println(n.isEmpty());
		//System.out.println(n.addAll(n));
		//n.removeAll(n);
		System.out.println(n.subList(1, 3));
		System.out.println(n.retainAll(n1));
		System.out.println(n.iterator());
		
		System.out.println(n);
		n.clear();

	}
}
