package demo;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetCollections {
	public static void main(String[] args) {

		Set<Object> n = new HashSet<>();

		n.add("cat");
		n.add(5);
		n.add('H');
		n.add("cat");
		//n.add(null);
		//n.add(null);
		
		System.out.println(n);
		
		Set<String> n1 = new LinkedHashSet<String>();
		//n1.add("cat");
		n1.add("5");
		n1.add("H");
		n1.add("cat");
		n1.add("rat");
		//n1.add(null);
		//n1.add(null);
		System.out.println(n1);
		
		
		Set<String> n2 = new TreeSet<String>();
		//n1.add("cat");
		n2.add("5");
		n2.add("H");
		n2.add("Cat");
		n2.add("rat");
		n2.add("Apple");
		n2.add("bbbb");
		n2.addAll(n1);
		n1.contains("H");
		n.clear();
		n.isEmpty();
		n1.remove("cat");
		System.out.println(n1);
		n1.size();
		n.retainAll(n2);
		System.out.println(n);
		n.removeAll(n1);
		System.out.println(n1);
		System.out.println(n2);
		
	}
}
