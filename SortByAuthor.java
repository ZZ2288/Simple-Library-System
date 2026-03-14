package application;

import java.util.Comparator;

public class SortByAuthor implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		if (o1 instanceof Book && o2 instanceof Book) {
			Book b1 = (Book) o1;
			Book b2 = (Book) o2;
			return b1.getAuthor().get().compareTo(b2.getAuthor().get());
		}
		return 0;
	}

}
