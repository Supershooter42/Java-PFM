package application;

	import java.io.IOException;
	import java.util.ArrayList;

	import javafx.event.ActionEvent;
	import javafx.fxml.FXML;
	import javafx.fxml.FXMLLoader;
	import javafx.geometry.Insets;
	import javafx.scene.Node;
	import javafx.scene.Parent;
	import javafx.scene.Scene;
	import javafx.scene.control.Alert;
	import javafx.scene.control.Alert.AlertType;
	import javafx.scene.control.Button;
	import javafx.scene.control.ButtonType;
	import javafx.scene.control.CheckBox;
	import javafx.scene.control.Label;
	import javafx.scene.control.TextField;
	import javafx.scene.image.Image;
	import javafx.scene.image.ImageView;
	import javafx.scene.layout.AnchorPane;
	import javafx.scene.layout.HBox;
	import javafx.scene.layout.VBox;
	import javafx.scene.shape.Circle;
	import javafx.stage.Stage;
import PFM.DatabaseManager;
import PFM.Entry;
	import PFM.RecurringEntry;
	import PFM.EntryList;
import PFM.EntryType;
	
	
public class EntryController {
	
	


		private final static int HEIGHTINPX = 35;
		private final static int WIDTHOFFIELDSINPX = 150;
		private Stage stage;
		private Scene scene;
		private Parent root;
		
		
		@FXML
		private VBox entryContainer;
		@FXML
		private Button addEntryButton;
		@FXML
		private Button saveAndExitToMainButton;
		@FXML
		private Label titleLabel;
		@FXML
		public void initialize() {
			rePopulateBoxesWithDB();
			System.out.println("ok");
		}
		@FXML
		private HBox addEntryRowBelow() {	
			long rowIndex = entryContainer.getChildren().stream()
				    .filter(node -> node instanceof HBox)
				    .count();

			
			
		    Label nameLabel = new Label("Entry: " + (rowIndex + 1));
		    nameLabel.setPrefHeight(HEIGHTINPX);
		    nameLabel.setPrefWidth(60);
		    
		    TextField categoryField = new TextField("Ex: Food");
		    categoryField.setPrefWidth(WIDTHOFFIELDSINPX);
		    categoryField.setPrefHeight(HEIGHTINPX);
		    
		    TextField amountField = new TextField("Ex: 200");
		    amountField.setPrefWidth(WIDTHOFFIELDSINPX);
		    amountField.setPrefHeight(HEIGHTINPX);
		    
		    TextField recurringDaysField = new TextField("Ex: 30");
		    recurringDaysField.setPrefWidth(200);
		    recurringDaysField.setPrefHeight(HEIGHTINPX);
		    
		    Button addEntryButton = new Button("Add new entry");
		    addEntryButton.setPrefWidth(100);
		    addEntryButton.setPrefHeight(HEIGHTINPX);
		    
		    Button deleteEntryButton = new Button("Delete entry");
		    deleteEntryButton.setPrefWidth(100);
		    deleteEntryButton.setPrefHeight(HEIGHTINPX);
		    

		    // Put fields in HBox
		    HBox newRow = new HBox(20, nameLabel, categoryField, amountField, recurringDaysField, addEntryButton, deleteEntryButton);
		    newRow.setPadding(new Insets(5));
		    
		    
		    addEntryButton.setUserData(newRow);
		    addEntryButton.setOnAction(this::handleAddBelow);
		    deleteEntryButton.setUserData(newRow);
		    deleteEntryButton.setOnAction(this::handleDeleteEntry);
		    return newRow;
		}
		
		public void handleAddBelow(ActionEvent event) {
		    Button sourceButton = (Button) event.getSource();
		    HBox sourceRow = (HBox) sourceButton.getUserData();

		    int rowIndex = entryContainer.getChildren().indexOf(sourceRow);
		    entryContainer.getChildren().add(rowIndex + 1, addEntryRowBelow());
		    renumberEntries();
		}
		
		public void handleDeleteEntry(ActionEvent event) {
		    Button sourceButton = (Button) event.getSource();
		    HBox sourceRow = (HBox) sourceButton.getUserData();
		    EntryType entryType = getEntryType();
		    
		    
		    Entry entry = (Entry) sourceRow.getUserData();
		    
		    if (entry != null) {
		    	DatabaseManager.removeEntryFromTable(entry, entryType);
		    }

		    
		    entryContainer.getChildren().remove(sourceRow);
		    renumberEntries();
		}

		private void renumberEntries() {
			int index = 1;
		
			for (Node node : entryContainer.getChildren()) {
				Label entryLabel = (Label) ((HBox) node).getChildren().get(0);
				entryLabel.setText("Entry: " + index);
				index++;
			}
		}
		
		private ArrayList<Entry> getEntries(){
			ArrayList<Entry> entryList = new ArrayList<Entry>();
			for (Node row : entryContainer.getChildren()) {
				HBox row1 = (HBox) row;
				
				TextField categoryField = (TextField) row1.getChildren().get(1);
	            TextField amountField = (TextField) row1.getChildren().get(2);
	            TextField recurringTimeField = (TextField) row1.getChildren().get(3);
	            
	            
	            Entry entry = (Entry) row1.getUserData();
	            
	            String category = categoryField.getText();
	            int amount = parseIntOrDefault(amountField.getText(), 0);
	            int recurringDays = parseIntOrDefault(recurringTimeField.getText(), 0);
	            //if entry is new it == null
				if(entry == null) {
					//set to -1 for detection if it is a new entry
		            if (recurringDays > 0) {
		                entryList.add(new RecurringEntry(-1,category, amount, recurringDays));
		            } else {
		                entryList.add(new Entry(-1,category, amount));
		            }
				}else {
					entry.setCategory(category);
					entry.setAmount(amount);
					if (entry instanceof RecurringEntry recurrEntry) {
						recurrEntry.getRecurringDays(recurringDays);
						entryList.add(recurrEntry);
					}else {
					entryList.add(entry);
					}
				}
			}
			
			return entryList;
			
		}
		
		
		private static int parseIntOrDefault(String text, int defaultValue) {
		    try {
		        return Integer.parseInt(text);
		    } catch (NumberFormatException e) {
		        return defaultValue;
		    }
		}
		@FXML
		private void switchToHomeScene(ActionEvent event) throws IOException {
			
			
			EntryType entryType = getEntryType();
			DatabaseManager.addEntryListToTable(getEntries(), entryType);
			
			
			Parent root = FXMLLoader.load(getClass().getResource("HomePage.fxml"));
			stage = (Stage)((Node)event.getSource()).getScene().getWindow();
			scene = new Scene(root);
			stage.setScene(scene);
			stage.show();
		}
		
		private void rePopulateBoxesWithDB() {
			entryContainer.getChildren().clear();
			EntryType entryType = getEntryType();
			ArrayList<Entry> savedEntries = DatabaseManager.getEntriesFromTable(entryType);
			if (savedEntries.size() == 0) {
				addFirstEntryRow();
			}
			
			for(Entry entry : savedEntries) {
				HBox row = addEntryRowBelow();
				row.setUserData(entry);
				TextField category = (TextField) row.getChildren().get(1);
				TextField amount = (TextField) row.getChildren().get(2);
				TextField recurring = (TextField) row.getChildren().get(3);
				
				category.setText(entry.getCategory());
				amount.setText(String.valueOf(entry.getAmount()));
				
				if (entry instanceof RecurringEntry recurringEntry) {
					recurring.setText(String.valueOf(recurringEntry.getDaysUntillNextPayment()));
				}else {
					recurring.setText("0");
				}
				
			entryContainer.getChildren().add(row);
			}
			
		}
		
		private EntryType getEntryType() {
			String labelText = titleLabel.getText();
			EntryType entryType;
			if(labelText.equals("Add Income Entry")) {
				entryType = EntryType.INCOME;
			}else if (labelText.equals("Add Budget Entry")) {
				entryType = EntryType.BUDGET;
			}else if (labelText.equals("Add Expense Entry")) {
				entryType = EntryType.EXPENSE;
			} else {
				Alert alert = new Alert(AlertType.ERROR, "Unknown entry type: " + labelText, ButtonType.OK);
			    alert.showAndWait();
			    throw new IllegalStateException("Invalid entry type label: " + labelText);
			}
			return entryType;
		}
		
		private void addFirstEntryRow() {
			Label nameLabel = new Label("Entry: " + (1));
		    nameLabel.setPrefHeight(HEIGHTINPX);
		    nameLabel.setPrefWidth(60);
		    
		    TextField categoryField = new TextField("Ex: Food");
		    categoryField.setPrefWidth(WIDTHOFFIELDSINPX);
		    categoryField.setPrefHeight(HEIGHTINPX);
		    
		    TextField amountField = new TextField("Ex: 200");
		    amountField.setPrefWidth(WIDTHOFFIELDSINPX);
		    amountField.setPrefHeight(HEIGHTINPX);
		    
		    TextField recurringDaysField = new TextField("Ex: 30");
		    recurringDaysField.setPrefWidth(200);
		    recurringDaysField.setPrefHeight(HEIGHTINPX);
		    
		    Button addEntryButton = new Button("Add new entry");
		    addEntryButton.setPrefWidth(100);
		    addEntryButton.setPrefHeight(HEIGHTINPX);
		    
		    Button deleteEntryButton = new Button("Delete entry");
		    deleteEntryButton.setPrefWidth(100);
		    deleteEntryButton.setPrefHeight(HEIGHTINPX);
		    
		    HBox newRow = new HBox(20, nameLabel, categoryField, amountField, recurringDaysField, addEntryButton, deleteEntryButton);
		    newRow.setPadding(new Insets(5));
		    entryContainer.getChildren().add(0, newRow);
		    addEntryButton.setUserData(newRow);
		    addEntryButton.setOnAction(this::handleAddBelow);
		    deleteEntryButton.setUserData(newRow);
		    deleteEntryButton.setOnAction(this::handleDeleteEntry);
		}

}
