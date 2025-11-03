package application;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import PFM.DatabaseManager;
import PFM.Entry;
import PFM.EntryType;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class StatusController {
	private Stage stage;
	private Scene scene;
	
	
	@FXML
	private Button goBackToHomeButton;
	@FXML
	private BarChart<String, Number> totalBudgetChart;
	@FXML
	private BarChart<String, Number> totalExpenseChart;
	@FXML
	private BarChart<String, Number> overBudgetChart;
	
	private CategoryAxis xAxis = new CategoryAxis();
	
	private NumberAxis yAxis = new NumberAxis();
	
	
	@FXML
	public void initialize() {
		displayTotalOfChart(DatabaseManager.getEntriesFromTable(EntryType.BUDGET), totalBudgetChart);
		displayTotalOfChart(DatabaseManager.getEntriesFromTable(EntryType.EXPENSE), totalExpenseChart);
		compareDifferenceOfTwoEntryLists(DatabaseManager.getEntriesFromTable(EntryType.BUDGET),DatabaseManager.getEntriesFromTable(EntryType.EXPENSE),overBudgetChart);
		
	}
	
	private void displayTotalOfChart(ArrayList<Entry> entriesList, BarChart<String,Number> chartPointer) {
		chartPointer.getData().clear();
		
		XYChart.Series<String, Number> totalExpenseSeries = new XYChart.Series<>();
		totalExpenseSeries.setName("Totalexpenses");
		for(Entry entry : entriesList) {
			totalExpenseSeries.getData().add(new XYChart.Data<>(entry.getCategory(),entry.getAmount()));
		}
		chartPointer.getData().add(totalExpenseSeries);
	}
	/**
	 * subtracts the negative list from the positive list to achieve a net positive result list to display in the chart
	 * @param entriesList1 positive list
	 * @param entriesList2 negative list
	 * @param chartPointer pointer to the bar chart to be used
	 */
	private void compareDifferenceOfTwoEntryLists(ArrayList<Entry> entriesList1, ArrayList<Entry> entriesList2, BarChart<String,Number> chartPointer) {
		chartPointer.getData().clear();
		
		ArrayList<Entry> netTotalList = new ArrayList<Entry>();
		XYChart.Series<String, Number> differenceOfEntriesSeries = new XYChart.Series<>();
		
		HashMap<String, Double> list1map = new HashMap<>();
	    HashMap<String, Double> list2map = new HashMap<>();
	    
	    // Populate maps with entries from both lists
	    for (Entry entry : entriesList1) {
	        list1map.put(entry.getCategory(), entry.getAmount());
	    }
	    
	    for (Entry entry : entriesList2) {
	        list2map.put(entry.getCategory(), entry.getAmount());
	    }
		//add all keys to hashset(duplicates not allowed)
		HashSet<String> keys = new HashSet<String>();
		keys.addAll(list1map.keySet());
	    keys.addAll(list2map.keySet());
		
		for(String str: keys) {
			Double list1val = list1map.getOrDefault(str,0.0);
			Double list2val = list2map.getOrDefault(str,0.0);
			Double newVal = list1val-list2val;
			differenceOfEntriesSeries.getData().add(new XYChart.Data<>(str,newVal));
			
			
		}
		
		chartPointer.getData().add(differenceOfEntriesSeries);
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
