package collections;

import java.util.ArrayList;

public class ArrayListMethod {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		
		al.add(34);
		al.add("keerthi");
		al.add("suresh");
		al.add(null);
		al.add(304.74);
		al.add(true);
		al.add("keerthi");
		
		System.out.println(al);
		
		System.out.println(al.contains("keerthi s"));
		System.out.println(al.get(2));
		System.out.println(al.isEmpty());
		System.out.println(al.size());
		System.out.println(al.remove(2));
		System.out.println(al.size());
		System.out.println(al.set(2, "ramesh"));
		System.out.println(al);
		
		
		ArrayList al2 = new ArrayList();
		al2.add("keerthi");
		al2.add(783);
		al2.add("34");
		al2.add("suresh");
		al2.add("war");
		al2.add(null);
		
//		al.retainAll(al2);
//		System.out.println(al);
//		al.removeAll(al2);
//		System.out.println(al);
//		
//		al.add(al2);
//		System.out.println(al);
		
		al.addAll(al2);
		System.out.println(al);
		
		ArrayList al3 = new ArrayList();
		
		for(int i = 1; i <= 10; i++) {
			al3.add(i);
		}
		
		System.out.println(al3);
		
		for(int i = 0; i < al3.size(); i++) {
			System.out.print(al3.get(i) + " ");
		}
		
		System.out.println();
		
		for(Object num : al3) {
			Integer i = (Integer) num;
			if(i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
	}

}
