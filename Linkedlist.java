package frames;
import java.util.*;
public class Linkedlist {
	public class linkedlist {
		public static void main(String[] args) {
			LinkedList <String> play=new LinkedList <>();
			play.add("song 1");
			play.add("song 2");
			System.out.println(play);
			play.addFirst("song 3");
			play.addLast("song 4");
			System.out.println(play);
			play.removeFirst();
			play.removeLast();
			System.out.println(play.getFirst());
			System.out.println(play.getLast());
			System.out.println(play);
			
			
			
			
		}

	}

}
