package frames;
import java.util.*;

public class Treeset {
		public static void main(String[] args) {
			TreeSet<Integer> marks=new TreeSet<>();
			marks.add(10);
			marks.add(40);
			marks.add(60);
			marks.add(80);
			System.out.println(marks);
			marks.add(10);
			marks.add(70);
			System.out.println(marks);
			System.out.println(marks.last());
			System.out.println(marks.first());
			marks.remove(50);
			System.out.println(marks);
			
		}

	}


