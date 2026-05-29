package com.example.demo11.controller;

import com.example.demo11.service.DbService;
import com.example.demo11.model.OrderView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.*;
import java.util.stream.Collectors;

public class OrderController {

    @FXML
    private RadioButton ascRB;

    @FXML
    private TableColumn<OrderView, String> carColumn;

    @FXML
    private ComboBox<String> clCB;

    @FXML
    private TableColumn<OrderView, String> clientColumn;

    @FXML
    private TableColumn<OrderView, String> dateColumn;

    @FXML
    private RadioButton descRB;

    @FXML
    private TableColumn<OrderView, String> numberColumn;

    @FXML
    private TableView<OrderView> orderTable;

    @FXML
    private TableColumn<OrderView, String> phoneColumn;

    @FXML
    private TextField searchField;

    @FXML
    private Label sizeLabel;

    @FXML
    private ListView<String> sortLV;

    @FXML
    private Label sumLabel;

    @FXML
    private TableColumn<OrderView, String> totalColumn;

    private final static DbService service = new DbService();
    private final static ObservableList<OrderView> masterList = FXCollections.observableArrayList();

    @FXML
    void initialize(){
        try{
            clientColumn.setCellValueFactory(new PropertyValueFactory<>("client"));
            carColumn.setCellValueFactory(new PropertyValueFactory<>("car"));
            numberColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
            phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
            dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
            totalColumn.setCellValueFactory(new PropertyValueFactory<>("total"));

            masterList.setAll(service.findAll());
            orderTable.setItems(masterList);

            Set<String> unique = new HashSet<>();
            for (var o : masterList)
                unique.add(o.getClient());
            clCB.getItems().addAll(unique);
            sortLV.getItems().addAll("Клиент", "Автомобиль", "Гос. номер", "Телефон", "Дата ремонта", "Сумма");

            ToggleGroup tx = new ToggleGroup();
            ascRB.setToggleGroup(tx);
            descRB.setToggleGroup(tx);
            ascRB.setOnAction(_ -> filtered());
            descRB.setOnAction(_ -> filtered());

            updateLabel(masterList);

            applyHighlight(clientColumn);
            applyHighlight(carColumn);
            applyHighlight(numberColumn);
        } catch (Exception e) {
            show(e.getMessage());
        }
    }

    void filtered(){
        try{
            String search = searchField.getText() != null? searchField.getText().toLowerCase() : "";
            String client = clCB.getValue() != null? clCB.getValue().toLowerCase() : "";
            String sorted = sortLV.getSelectionModel().getSelectedItem();

            var result = masterList.stream()
                    .filter(x -> search.isEmpty() || x.getClient().toLowerCase().contains(search)
                            || x.getCar().toLowerCase().contains(search)
                            || x.getNumber().toLowerCase().contains(search)
                            || x.getPhone().toLowerCase().contains(search))
                    .filter(x -> client.isEmpty() || x.getClient().toLowerCase().contains(client))
                    .collect(Collectors.toCollection(ArrayList::new));

            if (sorted != null){
                Comparator<OrderView> comparator = switch (sorted) {
                    case "Клиент" -> Comparator.comparing(OrderView::getClient);
                    case "Автомобиль" -> Comparator.comparing(OrderView::getCar);
                    case "Гос. номер" -> Comparator.comparing(OrderView::getNumber);
                    case "Телефон" -> Comparator.comparing(OrderView::getPhone);
                    case "Дата ремонта" -> Comparator.comparing(OrderView::getDate);
                    case "Сумма" -> Comparator.comparing(OrderView::getTotal);
                    default -> null;
                };

                if (comparator != null){
                    if (!ascRB.isSelected()) comparator = comparator.reversed();
                    result.sort(comparator);
                }
            }

            orderTable.setItems(FXCollections.observableArrayList(result));
            updateLabel(result);
            orderTable.refresh();
        }
        catch (Exception e){
            show(e.getMessage());
        }
    }

    void applyHighlight(TableColumn<OrderView, String> cl){
        try{
            cl.setCellFactory(x -> new TableCell<>(){
                @Override
                protected void updateItem(String item, boolean empty){
                    super.updateItem(item,empty);
                    setText(empty || item == null? null : item);
                    setStyle(!empty && item != null &&
                            !searchField.getText().trim().isEmpty() &&
                            item.toLowerCase().contains(searchField.getText().toLowerCase())?
                            "-fx-background-color: yellow" : "");
                }
            });
        }
        catch (Exception e){
            show(e.getMessage());
        }
    }

    void updateLabel(List<OrderView> list){
        sizeLabel.setText("Всего заказов: " + list.size());
        sumLabel.setText("Общая сумма: " + list.stream().mapToDouble(OrderView::getTotal).sum());
    }

    @FXML
    void filterAction(ActionEvent event) {
        filtered();
    }

    @FXML
    void resetAction(ActionEvent event) {
        try{
            sortLV.getSelectionModel().clearSelection();
            searchField.clear();
            clCB.setValue("");
            updateLabel(masterList);
            orderTable.setItems(masterList);
            orderTable.refresh();
        }
        catch (Exception e){
            show(e.getMessage());
        }
    }

    @FXML
    void searchAction(ActionEvent event) {
        filtered();
    }

    void show(String message){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Произошла ошибка");
        alert.setContentText(message);
    }

}
