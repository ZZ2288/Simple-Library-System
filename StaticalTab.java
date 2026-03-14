package application;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.ArrayList;
import java.util.Collections;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.*;

public class StaticalTab extends Tab {
	private TextField r4tf, countmaxytf, countmintfy, r5tf, r6tf, r7tf;

	public StaticalTab() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #654321;");
		pane.setPadding(new Insets(20));
		RadioButton r1 = radioStyle("Books by Category: ");
		TextField r1tf = new TextField();
		r1tf.setPromptText("Enter the Category");
		TextField r1antf = new TextField();
		RadioButton r2 = radioStyle("Books by Author : ");
		TextField r2tf = new TextField();
		r2tf.setPromptText("Enter the Author");

		TextField r2antf = new TextField();

		RadioButton r3 = radioStyle("Number of books\n published by year");

		TextField r3tf = new TextField();
		TextField r3antf = new TextField();
		r3tf.setPromptText("Enter the Year");

		RadioButton r4 = radioStyle("Year with Maximum\nPublications: ");
		r4tf = new TextField();
		r4tf.setPromptText("The Year is : ");

		Label countmaxy = labelStyle(" count of books");
		countmaxytf = new TextField();

		RadioButton r5 = radioStyle("Year with Minimum\nPublications: ");
		r5tf = new TextField();
		r5tf.setPromptText("The Year is :");

		Label countminy = labelStyle("count of books");
		countmintfy = new TextField();

		RadioButton r6 = radioStyle("Author with Maximum\nPublications");
		r6tf = new TextField();
		r6tf.setPromptText("The Author is : ");

		Label titlemax = labelStyle("Books Titles: ");

		RadioButton r7 = radioStyle("Author with Minimum\nPublications");
		r7tf = new TextField();
		r7tf.setPromptText("the Author is : ");
		Label titlemin = labelStyle("Books Titles: ");
		RadioButton r8 = radioStyle("Enter the author name :");
		TextField activetf = new TextField();
		TextField activean = new TextField();
		VBox maxauthor = new VBox();
		VBox minauthor = new VBox();
		VBox maxvbox = new VBox(20, titlemax, maxauthor);
		VBox minvbox = new VBox(20, titlemin, minauthor);

		r1.setOnAction(e -> {
			for (Book book : MainTab.viewarr) {
				System.out.println(book.toString());
			}
			if (r1tf.getText().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "please enter the Category ", "Null Text Field ");

			} else {
				String cat = r1tf.getText();
				int total = 0;
				for (Book book : MainTab.viewarr) {
					if (book.getCategory().get().equals(cat)) {
						total++;
					}
				}
				r1antf.setText(String.valueOf(total));
			}
		});

		r2.setOnAction(e -> {
			if (r2tf.getText().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "please enter the Author  ", "Null Text Field ");

			} else {
				String a = r2tf.getText();
				int total = 0;
				for (Book book : MainTab.viewarr) {
					if (book.getAuthor().get().equals(a)) {
						total++;
					}
				}
				r2antf.setText(String.valueOf(total));
			}
		});
		r3.setOnAction(e -> {
			int y = Integer.parseInt(r3tf.getText());
			if (r3tf.getText().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "please enter the Year  ", "Null Text Field ");

			} else {
				int total = 0;
				for (Book book : MainTab.viewarr) {
					if (book.getDate().get() == y) {
						total++;
					}
				}
				r3antf.setText(String.valueOf(total));
			}

		});
		r4.setOnAction(e -> {
			maxy();
		});
		r5.setOnAction(e -> {
			miny();
		});
		r6.setOnAction(e -> {

			maxauthor.getChildren().addAll(maxauthor());
			maxauthor.setAlignment(Pos.BOTTOM_LEFT);

		});
		r7.setOnAction(e -> {
			minauthor.getChildren().addAll(minauthor());
			minauthor.setAlignment(Pos.BOTTOM_LEFT);
		});
		r8.setOnAction(e -> {
			ArrayList<Integer> arr = new ArrayList();
			if (activetf.getText().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "please enter the Author Name   ", "Null Text Field ");

			}
			for (Book book : MainTab.viewarr) {
				String a = activetf.getText();
				if (book.getAuthor().get().equalsIgnoreCase(a)) {
					arr.add(book.getDate().get());
				}
			}
			Collections.sort(arr);
			int date = arr.getLast();
			int active = 2025 - date;
			if (active < 5) {
				activean.setText("Active");
			} else {
				activean.setText("Not Active");

			}
		});

		HBox hbox1 = new HBox(30, r1, r1tf, r1antf);
		HBox hbox2 = new HBox(30, r2, r2tf, r2antf);
		HBox hbox3 = new HBox(30, r3, r3tf, r3antf);
		HBox hbox4 = new HBox(30, r4, r4tf);
		HBox hbox5 = new HBox(30, r5, r5tf);
		HBox hbox6 = new HBox(30, r6, r6tf);
		HBox hbox7 = new HBox(30, r7, r7tf);
		HBox hbox8 = new HBox(20, countmaxy, countmaxytf);
		HBox hbox9 = new HBox(20, countminy, countmintfy);
		HBox hbox10 = new HBox(30, hbox6, maxvbox);
		HBox hbox11 = new HBox(30, hbox7, minvbox);
		HBox hbox12 = new HBox(30, hbox4, hbox8);
		HBox hbox13 = new HBox(30, hbox5, hbox9);

		HBox button = new HBox(20, r8, activetf, activean);
		VBox vbox1 = new VBox(50, hbox1, hbox2, hbox12, hbox10);
		VBox vbox2 = new VBox(50, hbox3, button, hbox13, hbox11);
		HBox middle = new HBox(100, vbox1, vbox2);
		middle.setAlignment(Pos.CENTER);
		VBox main = new VBox();
		main.getChildren().add(middle);
		main.setAlignment(Pos.CENTER);
		pane.setCenter(main);
		this.setContent(pane);
		this.setGraphic(new ImageView(new Image("file:src/icons8-statistics-50.png")));
		this.setText("Statical Tab  ");
	}

	private RadioButton radioStyle(String s1) {
		RadioButton r = new RadioButton(s1);
		r.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill:white;");
		return r;

	}

	private Label labelStyle(String text) {
		Label label = new Label(text);
		label.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 10px;");
		return label;
	}

	private Alert showalert(AlertType type, String s1, String s2, String s3) {
		Alert addalert = new Alert(type);
		addalert.setTitle(s1);
		addalert.setHeaderText(s2);
		addalert.setContentText(s2);
		addalert.showAndWait();
		return addalert;
	}

	private void maxy() {
		ArrayList<Integer> arr = new ArrayList();
		ArrayList<Integer> counts = new ArrayList<>();

		arr.clear();
		for (Book book : MainTab.viewarr) {
			arr.add(book.getDate().get());
		}
		for (int ar : arr) {
			System.out.println(ar);
		}

		int maxc = 0;
		int maxelement = 0;

		for (int i = 0; i < arr.size(); i++) {
			int count = 0;
			if (counts.contains(arr.get(i))) {
				continue;
			}

			for (int j = 0; j < arr.size(); j++) {
				if (arr.get(i).equals(arr.get(j))) {
					count++;
				}
			}

			counts.add(arr.size());

			if (count > maxc) {
				maxc = count;
				maxelement = arr.get(i);
			}

		}

		countmaxytf.setText(String.valueOf(maxc));
		r4tf.setText(String.valueOf(maxelement));

	}

	private void miny() {
		ArrayList<Integer> arr = new ArrayList();
		ArrayList<Integer> counts = new ArrayList<>();

		arr.clear();
		for (Book book : MainTab.viewarr) {
			arr.add(book.getDate().get());
		}
		for (int ar : arr) {
			System.out.println(ar);
		}

		int minc = Integer.MAX_VALUE;
		int minelement = 0;

		for (int i = 0; i < arr.size(); i++) {
			int count = 0;
			if (counts.contains(arr.get(i))) {
				continue;
			}

			for (int j = 0; j < arr.size(); j++) {
				if (arr.get(i).equals(arr.get(j))) {
					count++;
				}
			}

			counts.add(arr.size());

			if (count < minc) {
				minc = count;
				minelement = arr.get(i);
			}

		}

		countmintfy.setText(String.valueOf(minc));
		r5tf.setText(String.valueOf(minelement));
	}

	public VBox maxauthor() {
		// create three array lists arr (years ) counts (the count for each element )
		// titles ( to observe the titles for the author )
		ArrayList<String> arr = new ArrayList();
		ArrayList<Integer> counts = new ArrayList<>();
		ArrayList<String> titles = new ArrayList();
		int max = 0;
		String maxelement = "";
		// clear any element in the array list
		arr.clear();
		for (Book book : MainTab.viewarr) {
			arr.add(book.getAuthor().get());

		}
		for (String au : arr) {
			System.out.println(au);
		}
		for (int i = 0; i < arr.size(); i++) {
			int count = 0;
			// if the element in arr list is already exist in count list skip that element

			if (counts.contains(arr.get(i))) {
				continue;
			}
			// to check if there is any duplicate author and if it is true will increment
			// the count by 1
			for (int j = 0; j < arr.size(); j++) {
				if (arr.get(i).equals(arr.get(j))) {
					count++;
				}
			}

			counts.add(arr.size());
			// for each round in the loop will search for the maximum author mentioned

			if (count > max) {
				max = count;
				maxelement = arr.get(i);
			}

		}
		// print the author name in the text field

		r6tf.setText(maxelement);
		for (Book book : MainTab.viewarr) {
			if (book.getAuthor().get().equalsIgnoreCase(maxelement)) {
				titles.add(book.getTitle().get());
			}
		}
		// print all the titles using Vbox

		VBox maxvbox = new VBox();
		maxvbox.setPadding(new Insets(10));
		maxvbox.getChildren().clear();
		for (String tit : titles) {
			Label t = labelStyle(tit);
			maxvbox.getChildren().add(t);
		}
		return maxvbox;
	}

	public VBox minauthor() {
		// create three array lists arr (years ) counts (the count for each element )
		// titles ( to observe the titles for the author )
		ArrayList<String> arr = new ArrayList();
		ArrayList<Integer> counts = new ArrayList<>();
		ArrayList<String> titles = new ArrayList();
		int min = Integer.MAX_VALUE;
		String minelement = "";
		// clear any element in the array list
		arr.clear();
		for (Book book : MainTab.viewarr) {
			arr.add(book.getAuthor().get());

		}
		for (Book book : MainTab.viewarr) {
			System.out.println(book );
		}
		for (int i = 0; i < arr.size(); i++) {
			int count = 0;
			// if the element in arr list is already exist in count list skip that element
			if (counts.contains(arr.get(i))) {
				continue;
			}
			// to check if there is any duplicate author and if it is true will increment
			// the count by 1
			for (int j = 0; j < arr.size(); j++) {
				//
				if (arr.get(i).equals(arr.get(j))) {
					count++;
				}
			}

			counts.add(arr.size());
			// for each round in the loop will search for the minimum author mentioned
			if (count < min) {
				min = count;
				minelement = arr.get(i);
			}

		}
		// print the author name in the text field
		r7tf.setText(minelement);
		for (Book book : MainTab.viewarr) {
			if (book.getAuthor().get().equalsIgnoreCase(minelement)) {
				titles.add(book.getTitle().get());
			}
		}
		// print all the titles using Vbox
		VBox minavbox = new VBox();
		minavbox.setPadding(new Insets(10));
		minavbox.getChildren().clear();
		for (String tit : titles) {
			Label t = labelStyle(tit);
			minavbox.getChildren().add(t);
		}
		return minavbox;
	}

}
