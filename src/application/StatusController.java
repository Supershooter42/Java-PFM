package application;

import java.io.IOException;
import java.util.ArrayList;

import PFM.Entry;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class StatusController {
	private Stage stage;
	private Scene scene;
	
	
	@FXML
	private Button goBackToHomeButton;
	@FXML
	private BarChart incomeChart;
	@FXML
	private BarChart expenseChart;
	
	private void displayIncomeChart(ArrayList<Entry> incomeEntries) {
		
		
		
		
		
	}
	
	
	@FXML
	private void switchToHomeScene(ActionEvent event) throws IOException {
		Parent root = FXMLLoader.load(getClass().getResource("HomePage.fxml"));
		stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		scene = new Scene(root);
		stage.setScene(scene);
		stage.show();
	}
	
	
	

}
