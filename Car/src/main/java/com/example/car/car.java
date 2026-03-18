package com.example.car;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class car extends Application {

    ObservableList<Car> carList = FXCollections.observableArrayList();
    TableView<Car> table = new TableView<>();

    @Override
    public void start(Stage stage) {

        TextField licenseField = new TextField();
        TextField brandField = new TextField();
        TextField modelField = new TextField();
        TextField colorField = new TextField();
        TextField yearField = new TextField();
        TextField searchField = new TextField();
        Label resultLabel = new Label();

        // ===== Table Columns =====
        TableColumn<Car, String> licenseCol = new TableColumn<>("ทะเบียน");
        licenseCol.setCellValueFactory(new PropertyValueFactory<>("licensePlate"));

        TableColumn<Car, String> brandCol = new TableColumn<>("ยี่ห้อ");
        brandCol.setCellValueFactory(new PropertyValueFactory<>("brand"));

        TableColumn<Car, String> modelCol = new TableColumn<>("รุ่น");
        modelCol.setCellValueFactory(new PropertyValueFactory<>("model"));

        TableColumn<Car, String> colorCol = new TableColumn<>("สี");
        colorCol.setCellValueFactory(new PropertyValueFactory<>("color"));

        TableColumn<Car, Integer> yearCol = new TableColumn<>("ปี");
        yearCol.setCellValueFactory(new PropertyValueFactory<>("year"));

        table.getColumns().addAll(licenseCol, brandCol, modelCol, colorCol, yearCol);
        table.setItems(carList);

        // ===== Buttons =====
        Button addBtn = new Button("เพิ่มรถ");
        Button deleteBtn = new Button("ลบ");
        Button searchBtn = new Button("ค้นหา");

        // ===== Add =====
        addBtn.setOnAction(e -> {
            try {
                Car car = new Car(
                        licenseField.getText(),
                        brandField.getText(),
                        modelField.getText(),
                        colorField.getText(),
                        Integer.parseInt(yearField.getText())
                );

                carList.add(car);
                resultLabel.setText("เพิ่มรถสำเร็จ");

                licenseField.clear();
                brandField.clear();
                modelField.clear();
                colorField.clear();
                yearField.clear();

            } catch (NumberFormatException ex) {
                resultLabel.setText("กรุณาใส่ปีเป็นตัวเลข");
            }
        });

        // ===== Delete =====
        deleteBtn.setOnAction(e -> {
            Car selected = table.getSelectionModel().getSelectedItem();

            if (selected != null) {
                carList.remove(selected);
                resultLabel.setText("ลบแล้ว");
            } else {
                resultLabel.setText("กรุณาเลือกก่อนลบ");
            }
        });

        // ===== Search =====
        searchBtn.setOnAction(e -> {
            String keyword = searchField.getText();

            for (Car car : carList) {
                if (car.getLicensePlate().contains(keyword)) {
                    resultLabel.setText("พบ: " + car.getBrand() + " " + car.getModel());
                    return;
                }
            }
            resultLabel.setText("ไม่พบข้อมูล");
        });

        // ===== Layout =====
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);

        form.add(new Label("ทะเบียน"), 0, 0);
        form.add(licenseField, 1, 0);

        form.add(new Label("ยี่ห้อ"), 0, 1);
        form.add(brandField, 1, 1);

        form.add(new Label("รุ่น"), 0, 2);
        form.add(modelField, 1, 2);

        form.add(new Label("สี"), 0, 3);
        form.add(colorField, 1, 3);

        form.add(new Label("ปี"), 0, 4);
        form.add(yearField, 1, 4);

        form.add(addBtn, 1, 5);

        HBox control = new HBox(10, searchField, searchBtn, deleteBtn);

        VBox root = new VBox(15, form, control, table, resultLabel);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 600, 500));
        stage.setTitle("Car Management System");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    // ===== Model Class =====
    public static class Car {
        private String licensePlate;
        private String brand;
        private String model;
        private String color;
        private int year;

        public Car(String licensePlate, String brand, String model, String color, int year) {
            this.licensePlate = licensePlate;
            this.brand = brand;
            this.model = model;
            this.color = color;
            this.year = year;
        }

        public String getLicensePlate() { return licensePlate; }
        public String getBrand() { return brand; }
        public String getModel() { return model; }
        public String getColor() { return color; }
        public int getYear() { return year; }
    }
}