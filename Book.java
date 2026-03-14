package application;

import javafx.beans.property.*;

public class Book implements Comparable {
	private SimpleIntegerProperty id;
	private SimpleStringProperty category;
	private SimpleStringProperty author;
	private SimpleStringProperty title;
	private SimpleStringProperty isbn;
	private SimpleIntegerProperty date;

	public Book() {

	}

	public SimpleIntegerProperty getId() {
		return id;
	}

	public void setId(SimpleIntegerProperty id) {
		this.id = id;
	}

	public SimpleStringProperty getCategory() {
		return category;
	}

	public void setCategory(SimpleStringProperty category) {
		this.category = category;
	}

	public SimpleStringProperty getAuthor() {
		return author;
	}

	public void setAuthor(SimpleStringProperty author) {
		this.author = author;
	}

	public SimpleStringProperty getTitle() {
		return title;
	}

	public void setTitle(SimpleStringProperty title) {
		this.title = title;
	}

	public SimpleStringProperty getIsbn() {
		return isbn;
	}

	public void setIsbn(SimpleStringProperty isbn) {
		this.isbn = isbn;
	}

	public SimpleIntegerProperty getDate() {
		return date;
	}

	public void setDate(SimpleIntegerProperty date) {
		this.date = date;
	}

	public Book(int id, String category, String author, String title, String isbn, int year) {
		super();
		this.id = new SimpleIntegerProperty(id);
		this.category = new SimpleStringProperty(category);
		this.author = new SimpleStringProperty(author);
		this.title = new SimpleStringProperty(title);
		if(isbn.trim().matches("\\d{3}-\\d{10}"))
		this.isbn = new SimpleStringProperty(isbn);
		this.date = new SimpleIntegerProperty(year);

	}

	@Override
	public String toString() {
		return "Book [id=" + id.get() + ", category=" + category.get() + ", author=" + author.get() + ", title="
				+ title.get() + ", isbn=" + isbn.get() + ", date=" + date.get() + "]";
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof Book) {
			Book b = (Book) o;
			return Integer.compare(this.date.get(), b.date.get());

		}
		return 0;
	}

}
