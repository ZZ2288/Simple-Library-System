package application;

import java.io.File;
import java.io.FileWriter;

import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import java.util.*;

public class MainTab extends Tab {
	public static ObservableList<Book> viewarr;
	private Button back;
	private BorderPane mainpane;

	public MainTab() {
		// create the Main Tab constructor
		back = new Button("", new ImageView(new Image("file:src/icons8-back-50.png")));
		viewarr = FXCollections.observableArrayList();

		mainpane = new BorderPane();
		mainpane.setPadding(new Insets(20));
		mainpane.setStyle("-fx-background-color: #654321;");

		Button readfile = new Button("", new ImageView(new Image("file:src/icons8-add-file-50.png")));
		Button addbook = new Button("", new ImageView(new Image("file:src/icons8-add-book-50.png")));
		Button view = new Button("", new ImageView(new Image("file:src/icons8-view-50.png")));
		Button save = new Button("", new ImageView(new Image("file:src/icons8-save-50.png")));

		HBox hbox1 = new HBox(20, save, readfile);
		HBox hbox2 = new HBox(20, addbook, view);
		hbox1.setAlignment(Pos.CENTER_LEFT);
		hbox2.setAlignment(Pos.CENTER_LEFT);

		VBox vbox = new VBox(20, hbox1, hbox2);
		vbox.setAlignment(Pos.CENTER_LEFT);

		ImageView image = new ImageView(new Image(
				"file:src/Library books in a library books in library shelves bookshelf full bookshelf Generative AI _ Premium AI-generated image.jpeg"));
		image.setPreserveRatio(true);
		image.setFitWidth(500);
		readfile.setOnAction(e -> {
			// when the user click in the button will let him choose file to read the info
			readFile();
		});
		addbook.setOnAction(e -> {
			this.setContent(AddPane());
		});
		save.setOnAction(e -> {
			// when the user click in the button will let him choose file to write in the
			// info

			writeFile();
		});

		view.setOnAction(e -> {
			// when the user click in this button will print the view pane with multiple
			// choices
			this.setContent(ViewTablePane());

		});
		HBox center = new HBox(100, vbox, image);
		center.setAlignment(Pos.CENTER);
		mainpane.setCenter(center);

		this.setContent(mainpane);

		this.setGraphic(new ImageView(new Image("file:src/icons8-home-page-50.png")));
		this.setText("Main  Tab ");

	}

	private void readFile() {
		try {
			FileChooser chooser = new FileChooser();
			chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files (*.txt)", "*.txt"));
			Scanner in = new Scanner(chooser.showOpenDialog(null));
			int id;
			String category;
			String author;
			String title;
			int year;
			String isbn;

			while (in.hasNext()) {
				String[] data = in.nextLine().split(",");
				id = Integer.parseInt(data[0]);
				title = data[1].trim();
				author = data[2].trim();
				category = data[3].trim();
				year = Integer.parseInt(data[4].trim());
				isbn = data[5];
				if (isAvailableYear(year) && isAvailableISBN(isbn))
					viewarr.add(new Book(id, category, author, title, isbn, year));

			}
			showalert(AlertType.INFORMATION, "Done", "The file is read successfully", "");

		} catch (Exception mm) {
			showalert(AlertType.INFORMATION, "Done", mm.getMessage(), "");

		}
	}

	private void writeFile() {
		FileChooser chooser = new FileChooser();
		chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files (*.txt)", "*.txt"));
		try (FileWriter writer = new FileWriter(chooser.showOpenDialog(null))) {
			System.out.println("Writing to the file...");

			if (viewarr != null && !viewarr.isEmpty()) {
				for (Book book : viewarr) {
					writer.write(book.getId().get() + "," + book.getTitle().get() + "," + book.getCategory().get() + ","
							+ book.getDate().get() + "," + book.getIsbn().get() + "\n");
				}
			} else {

			}
			showalert(AlertType.INFORMATION, "Done", "The file is write  successfully", "");

		} catch (Exception e) {
			System.out.println("An error occurred while writing to the file: " + e.getMessage());
		}
	}

	private BorderPane UpdatePane() {
		Button check = new Button("", new ImageView(new Image("file:src/icons8-check-50.png")));
		check.setPrefSize(20, 20);

		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #654321;");
		pane.setPadding(new Insets(60, 60, 60, 60));

		Label id = labelStyle("Book Id :");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Book ID");

		HBox hbox1 = new HBox(20, id, idtf, check);

		Label tit = labelStyle("Title  :");
		TextField tittf = new TextField();
		tittf.setPromptText("Enter the Book Title");

		HBox hbox2 = new HBox(20, tit, tittf);

		Label auth = labelStyle("Author :");
		TextField authtf = new TextField();
		authtf.setPromptText("Enter the Author Name ");

		HBox hbox3 = new HBox(20, auth, authtf);

		Label cat = labelStyle(" Category : ");
		TextField cattf = new TextField();
		cattf.setPromptText("Enter the Category");

		HBox hbox4 = new HBox(20, cat, cattf);

		Label year = labelStyle("Published Year :");

		TextField yeartf = new TextField();
		yeartf.setPromptText("Enter the Published Year");

		HBox hbox5 = new HBox(20, year, yeartf);

		Label isbn = labelStyle("ISBN :");
		TextField isbntf = new TextField();
		isbntf.setPromptText("Enter the ISBN");

		HBox hbox6 = new HBox(20, isbn, isbntf);

		HBox hbox7 = new HBox(50, hbox1, hbox2);
		HBox hbox8 = new HBox(50, hbox3, hbox4);
		HBox hbox9 = new HBox(50, hbox5, hbox6);

		VBox main = new VBox(50, hbox7, hbox8, hbox9);
		main.setAlignment(Pos.CENTER);

		HBox vbox = new HBox(main);
		vbox.setAlignment(Pos.CENTER);

		pane.setCenter(vbox);

		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));
		HBox buttons = new HBox(40, update, back);
		buttons.setAlignment(Pos.BOTTOM_CENTER);
		back.setPrefSize(20, 20);
		back.setOnAction(e -> this.setContent(ViewTablePane()));

		check.setOnAction(e -> {
			try {

				int bookid = Integer.parseInt(idtf.getText());
				boolean bookFound = false;

				for (Book book : viewarr) {
					if (book.getId().get() == bookid) {
						tittf.setText(book.getTitle().get());
						authtf.setText(book.getAuthor().get());
						yeartf.setText(String.valueOf(book.getDate().get()));
						cattf.setText(book.getCategory().get());
						isbntf.setText(book.getIsbn().get());

						bookFound = true;
						idtf.setEditable(false);
						isbntf.setEditable(false);
						break;
					}
				}

				if (!bookFound) {
					showalert(AlertType.ERROR, "ERROR", "Not found ", "Enter exist Book ID");
				}

			} catch (Exception ex) {
				System.out.println(ex.getMessage());
			}
		});

		update.setOnAction(e -> {
			try {
				if (idtf.getText().isEmpty() || tittf.getText().isEmpty() || isbntf.getText().isEmpty()
						|| cattf.getText().isEmpty() || yeartf.getText().isEmpty() || authtf.getText().isEmpty()) {
					showalert(AlertType.ERROR, "ERROR", "NULL ", "Enter All the Info");
				}

				String title = tittf.getText();
				String author = authtf.getText();
				String bookCategory = cattf.getText();
				int bookyear = Integer.parseInt(yeartf.getText());
				String bookisbn = isbntf.getText();
				int bookid = Integer.parseInt(idtf.getText());
				boolean bookUpdated = false;

				for (int i = 0; i < viewarr.size(); i++) {
					Book book = viewarr.get(i);
					if (book.getId().get() == bookid) {
						if (isAvailableYear(bookyear)) {
							viewarr.set(i, new Book(bookid, bookCategory, author, title, bookisbn, bookyear));

							bookUpdated = true;
							break;
						} else {
							showalert(AlertType.ERROR, "ERROR", "Invalid Year", "");
							break;

						}

					}
				}

				if (!bookUpdated) {
					System.out.println("No book found with the given ID.");
				}

			} catch (Exception ex) {
				System.out.println(ex.getMessage());
			}
		});

		pane.setBottom(buttons);
		return pane;
	}

	private Label labelStyle(String text) {
		Label label = new Label(text);
		label.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		return label;
	}

	private BorderPane ViewTablePane() {

		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(20));
		pane.setStyle("-fx-background-color: #654321;");
		// create the view table buttons
		Button delete = new Button("", new ImageView(new Image("file:src/icons8-remove-book-50.png")));
		Button search = new Button("", new ImageView(new Image("file:src/icons8-search-book-64.png")));
		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));
		// set the button size
		delete.setPrefSize(75, 75);
		search.setPrefSize(40, 40);
		update.setPrefSize(75, 75);
		back.setPrefSize(75, 75);
		TableView<Book> table = new TableView();

		HBox buttons = new HBox(20, delete, search, update, back);
		buttons.setAlignment(Pos.CENTER);

		ComboBox<String> box = new ComboBox<>();
		box.getItems().addAll("Title", "Author", "Published Year");
		box.setPromptText("Choose Sort Criteria");

		HBox top = new HBox(100, buttons, box);
		top.setAlignment(Pos.CENTER);
		pane.setTop(top);

		TableColumn<Book, Integer> c1 = new TableColumn<>("Book ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getId().asObject());
		c1.setPrefWidth(200);
		TableColumn<Book, String> c2 = new TableColumn<>("Title");
		c2.setCellValueFactory(cellData -> cellData.getValue().getTitle());
		c2.setPrefWidth(200);

		TableColumn<Book, String> c3 = new TableColumn<>("Author");
		c3.setCellValueFactory(cellData -> cellData.getValue().getAuthor());
		c3.setPrefWidth(200);

		TableColumn<Book, String> c4 = new TableColumn<>("Category");
		c4.setCellValueFactory(cellData -> cellData.getValue().getCategory());
		c4.setPrefWidth(200);

		TableColumn<Book, Integer> c5 = new TableColumn<>("Published Year");
		c5.setCellValueFactory(cellData -> cellData.getValue().getDate().asObject());
		c5.setPrefWidth(200);

		TableColumn<Book, String> c6 = new TableColumn<>("ISBN");
		c6.setCellValueFactory(cellData -> cellData.getValue().getIsbn());
		c6.setPrefWidth(200);
		table.setItems(viewarr);
		back.setOnAction(e -> this.setContent(mainpane));
		delete.setOnAction(e -> this.setContent(DeletePane()));
		update.setOnAction(e -> this.setContent(UpdatePane()));
		search.setOnAction(e -> this.setContent(SearchPane()));

		box.setOnAction(e -> {
			String sort = box.getValue();

			if (!sort.equals("Choose Sort Criteria")) {
				switch (sort.trim()) {
				case "Published Year":
					FXCollections.sort(viewarr);
					break;

				case "Author":
					FXCollections.sort(viewarr, new SortByAuthor());
					break;

				case "Title":
					FXCollections.sort(viewarr, new SortByTitle());
					break;

				}
			}
		});

		table.getColumns().addAll(c1, c2, c3, c4, c5, c6);
		pane.setCenter(table);

		return pane;
	}

	private BorderPane DeletePane() {
		// create the delete pane method
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(20));
		pane.setStyle("-fx-background-color: #654321;");
		Button delete = new Button("", new ImageView(new Image("file:src/icons8-remove-book-50.png")));
		Label id = labelStyle("Enter The Book ID :");
		back.setPrefSize(50, 50);

		TextField idtf = new TextField();
		HBox hbox = new HBox(20, id, idtf);
		TableView<Book> table = new TableView();
		TableColumn<Book, Integer> c1 = new TableColumn<>("Book ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getId().asObject());
		c1.setPrefWidth(200);
		TableColumn<Book, String> c2 = new TableColumn<>("Title");
		c2.setCellValueFactory(cellData -> cellData.getValue().getTitle());
		c2.setPrefWidth(200);

		TableColumn<Book, String> c3 = new TableColumn<>("Author");
		c3.setCellValueFactory(cellData -> cellData.getValue().getAuthor());
		c3.setPrefWidth(200);

		TableColumn<Book, String> c4 = new TableColumn<>("Category");
		c4.setCellValueFactory(cellData -> cellData.getValue().getCategory());
		c4.setPrefWidth(200);

		TableColumn<Book, Integer> c5 = new TableColumn<>("Published Year");
		c5.setCellValueFactory(cellData -> cellData.getValue().getDate().asObject());
		c5.setPrefWidth(200);

		TableColumn<Book, String> c6 = new TableColumn<>("ISBN");
		c6.setCellValueFactory(cellData -> cellData.getValue().getIsbn());
		c6.setPrefWidth(200);
		HBox top = new HBox(100, hbox, delete, back);
		table.getColumns().addAll(c1, c2, c3, c4, c5, c6);
		table.getItems().addAll(viewarr);
		delete.setOnAction(e -> {

			if (!idtf.getText().isEmpty()) {
				int bookid = Integer.parseInt(idtf.getText());
				for (Book book : viewarr) {
					if (bookid == book.getId().get()) {
						viewarr.remove(book);
						table.getItems().clear();
						table.getItems().addAll(viewarr);
					}
				}
			} else {
				showalert(AlertType.ERROR, "ERROR", "NULL ", "Enter The ID ");

			}
		});
		back.setOnAction(e -> this.setContent(ViewTablePane()));

		pane.setCenter(table);
		pane.setTop(top);

		return pane;
	}

	private BorderPane AddPane() {

		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #654321;");
		pane.setPadding(new Insets(60, 60, 60, 60));
		Label id = labelStyle("Book Id :");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Book ID:");
		HBox hbox1 = new HBox(20, id, idtf);
		Label tit = labelStyle("Title  :");
		TextField tittf = new TextField();
		tittf.setPromptText("Enter the Book Title:");

		HBox hbox2 = new HBox(20, tit, tittf);
		Label auth = labelStyle("Author :");

		TextField authtf = new TextField();
		authtf.setPromptText("Enter the Author Name :");

		HBox hbox3 = new HBox(20, auth, authtf);
		Label cat = labelStyle(" Category : ");
		TextField cattf = new TextField();
		cattf.setPromptText("Enter the Category");

		HBox hbox4 = new HBox(20, cat, cattf);
		Label year = labelStyle("Published Year :");

		TextField yeartf = new TextField();

		yeartf.setPromptText("Enter the Published Year ");

		HBox hbox5 = new HBox(20, year, yeartf);
		Label isbn = labelStyle("ISBN :");
		TextField isbntf = new TextField();
		isbntf.setPromptText(" 10 digits xxx-xxxxxxxxxx");

		HBox hbox6 = new HBox(20, isbn, isbntf);
		HBox hbox7 = new HBox(50, hbox1, hbox2);
		HBox hbox8 = new HBox(50, hbox3, hbox4);
		HBox hbox9 = new HBox(50, hbox5, hbox6);
		VBox main = new VBox(50, hbox7, hbox8, hbox9);
		main.setAlignment(Pos.CENTER);
		HBox vbox = new HBox(main);
		back.setPrefSize(20, 20);

		vbox.setAlignment(Pos.CENTER);
		pane.setCenter(vbox);
		Button add = new Button("", new ImageView(new Image("file:src/icons8-add-book-50.png")));
		add.setAlignment(Pos.BOTTOM_CENTER);
		add.setOnAction(e -> {
			try {
				if (idtf.getText().isEmpty() || tittf.getText().isEmpty() || isbntf.getText().isEmpty()
						|| cattf.getText().isEmpty() || yeartf.getText().isEmpty() || authtf.getText().isEmpty()) {
					showalert(AlertType.ERROR, "ERROR", "NULL ", "Enter All the Info");
				}
				int bookid = Integer.parseInt(idtf.getText());
				String title = tittf.getText();
				String author = authtf.getText();
				String bookcato = cattf.getText();
				int bookyear = Integer.parseInt(yeartf.getText());
				String bookisbn = isbntf.getText();
				boolean idExists = false;

				for (Book book : viewarr) {
					if (book.getId().get() == bookid) {
						showalert(AlertType.ERROR, "ERROR", "The ID number already exists", "Change the ID number");
						idExists = true;
						break;
					}
				}
				for (Book book : viewarr) {
					if (book.getIsbn().get().equalsIgnoreCase(bookisbn)) {
						showalert(AlertType.ERROR, "ERROR", "The ISBN number is  already exists",
								"Change the ISBN number");
						idExists = true;
						break;
					}
				}

				if (!idExists) {
					if (isAvailableYear(bookyear) && isAvailableISBN(bookisbn)) {
						viewarr.add(new Book(bookid, bookcato, author, title, bookisbn, bookyear));

					}

				}

			} catch (Exception mm) {
				showalert(AlertType.ERROR, "ERROR", mm.getMessage(), "");
			}
		});
		back.setOnAction(e -> this.setContent(mainpane));
		HBox button = new HBox(20, add, back);
		button.setAlignment(Pos.BOTTOM_CENTER);
		pane.setBottom(button);
		return pane;

	}

	public Alert showalert(AlertType type, String s1, String s2, String s3) {
		Alert addalert = new Alert(type);
		addalert.setTitle(s1);
		addalert.setHeaderText(s2);
		addalert.setContentText(s2);
		addalert.showAndWait();
		return addalert;
	}

	private BorderPane SearchPane() {
		ObservableList<Book> copy = FXCollections.observableArrayList();
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(20));
		pane.setStyle("-fx-background-color: #654321;");

		Button search = new Button("", new ImageView(new Image("file:src/icons8-search-book-64.png")));

		Label id = labelStyle("Enter the Book ID:");
		TextField idtf = new TextField();
		HBox hbox1 = new HBox(10, id, idtf);
		hbox1.setAlignment(Pos.CENTER_LEFT);

		Label tit = labelStyle("Enter the Title:");
		TextField tittf = new TextField();
		HBox hbox2 = new HBox(10, tit, tittf);
		hbox2.setAlignment(Pos.CENTER_LEFT);
		RadioButton r3 = radioStyle("Author");
		Label author = labelStyle("Enter the Author Name :");
		TextField authortf = new TextField();
		HBox hbox3 = new HBox(10, author, authortf);
		ToggleGroup group = new ToggleGroup();
		RadioButton r1 = radioStyle("Book ID");
		RadioButton r2 = radioStyle("Title");
		r1.setToggleGroup(group);
		r2.setToggleGroup(group);
		r3.setToggleGroup(group);
		HBox hpane = new HBox();

		r1.setSelected(true);
		hpane.getChildren().add(hbox1);
		// add the layout as selected the selected radio button
		r1.setOnAction(e -> {
			if (r1.isSelected()) {
				hpane.getChildren().clear();
				hpane.getChildren().add(hbox1);
				hpane.setAlignment(Pos.TOP_LEFT);
			}
		});

		r2.setOnAction(e -> {
			if (r2.isSelected()) {
				hpane.getChildren().clear();
				hpane.getChildren().add(hbox2);
				hpane.setAlignment(Pos.TOP_LEFT);
			}
		});
		r3.setOnAction(e -> {
			if (r3.isSelected()) {
				hpane.getChildren().clear();
				hpane.getChildren().add(hbox3);
				hpane.setAlignment(Pos.TOP_LEFT);
			}
		});
		TableView<Book> table = new TableView<>();
		table.setPrefHeight(400);
		VBox buttons = new VBox(10, r1, r2, r3);
		HBox top = new HBox(20, buttons, hpane, search, back);
		top.setAlignment(Pos.CENTER_LEFT);

		TableColumn<Book, Integer> c1 = new TableColumn<>("Book ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getId().asObject());
		c1.setPrefWidth(200);
		TableColumn<Book, String> c2 = new TableColumn<>("Title");
		c2.setCellValueFactory(cellData -> cellData.getValue().getTitle());
		c2.setPrefWidth(200);

		TableColumn<Book, String> c3 = new TableColumn<>("Author");
		c3.setCellValueFactory(cellData -> cellData.getValue().getAuthor());
		c3.setPrefWidth(200);

		TableColumn<Book, String> c4 = new TableColumn<>("Category");
		c4.setCellValueFactory(cellData -> cellData.getValue().getCategory());
		c4.setPrefWidth(200);

		TableColumn<Book, Integer> c5 = new TableColumn<>("Published Year");
		c5.setCellValueFactory(cellData -> cellData.getValue().getDate().asObject());
		c5.setPrefWidth(200);

		TableColumn<Book, String> c6 = new TableColumn<>("ISBN");
		c6.setCellValueFactory(cellData -> cellData.getValue().getIsbn());
		c6.setPrefWidth(200);

		table.getColumns().addAll(c1, c2, c3, c4, c5, c6);
		table.getItems().addAll(viewarr);

		search.setOnAction(e -> {
			if (viewarr != null) {

				RadioButton selected = (RadioButton) group.getSelectedToggle();
				if (!selected.getText().isEmpty()) {
					if (selected.getText().equalsIgnoreCase("Title")) {
						table.getItems().clear();

						table.getItems().addAll(viewarr);
						String title = tittf.getText().trim();

						for (Book book : viewarr) {

							if (book.getTitle().get().trim().equalsIgnoreCase(title)) {
								copy.clear();
								copy.add(book);
							}
						}

					} else if (selected.getText().equalsIgnoreCase("Book ID")) {
						table.getItems().clear();
						table.getItems().addAll(viewarr);

						try {
							int bookid = Integer.parseInt(idtf.getText().trim());

							for (Book book : viewarr) {
								if (book.getId().get() == bookid) {
									copy.clear();
									copy.add(book);
								}
							}
						} catch (Exception ex) {
							System.out.println("Invalid Book ID input.");
						}
					} else if (selected.getText().equalsIgnoreCase("Author")) {
						table.getItems().clear();

						String authorstr = authortf.getText().trim();
						for (Book book : viewarr) {
							if (book.getAuthor().get().trim().equalsIgnoreCase(authorstr)) {
								copy.add(book);
							}
						}

						table.getItems().addAll(copy);
					}

				}
			}

			table.getItems().clear();
			table.getItems().addAll(copy);
		});

		back.setOnAction(e -> {
			this.setContent(ViewTablePane());
		});

		pane.setCenter(table);
		pane.setTop(top);
		return pane;
	}

	private RadioButton radioStyle(String s1) {
		RadioButton r = new RadioButton(s1);
		r.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill:white;");
		return r;

	}

	private boolean isAvailableYear(int date) throws Exception {
		// making sure that year is available (less or equal than 2025)
		try {
			if (Calendar.getInstance().get(Calendar.YEAR) >= date) {
				return true;
			}
			throw new Exception("Invalid Year");
		} catch (Exception mm) {
			System.out.println(mm.getMessage());
		}
		throw new Exception("Invalid Year");
	}

	private boolean isAvailableISBN(String isbn) throws Exception {
		if (isbn != null && isbn.trim().matches("\\d{3}-\\d{10}")) {
			return true;
		}
		throw new Exception("Invalid ISBN");
	}

}
