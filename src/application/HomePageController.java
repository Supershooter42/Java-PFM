package application;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HomePageController {
	private Stage stage;
	private Scene scene;
	
	
	@FXML
	private Button goToAddEntryPage;
	@FXML
	private Button goToAddBudgetEntryScene;
	@FXML 
	private Button GoToStatusButton;
	@FXML
	private Button goToAddExpensetEntryScene1;
	
	@FXML
	public void switchToAddEntryPage(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("AddEntryPage.fxml"));
		stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
	public void switchToAddBudgetEntryPage(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("BudgetEntryPage.fxml"));
		stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
	public void switchToStatusPage(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("StatusPage.fxml"));
		stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
	public void switchToAddExpenseEntryPage(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("ExpensePage.fxml"));
		stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
	
	

}
