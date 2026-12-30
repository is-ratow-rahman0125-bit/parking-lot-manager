package com.parking.ui;

import com.parking.model.*;
import com.parking.service.ParkingService;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.time.LocalDate;
import java.util.*;

public class MainView extends VBox {
    private final ParkingService service = new ParkingService(createLot());
    private final Map<Spot, Label> cells = new HashMap<>();
    private final Map<Spot, String> ticketIds = new HashMap<>();
    private final ProgressBar bar = new ProgressBar(0);
    private final Label barText = new Label();
    private final Label message = new Label("Ready");
    private final TextField ticketField = new TextField();

    public MainView() {
        super(10);
        setPadding(new Insets(10));

        TextField plate = new TextField();
        plate.setPromptText("License plate");
        ComboBox<VehicleType> type = new ComboBox<>();
        type.getItems().addAll(VehicleType.values());
        type.setValue(VehicleType.CAR);
        CheckBox permit = new CheckBox("Handicapped permit");
        Button enter = new Button("Enter");
        enter.setOnAction(e -> park(plate, type.getValue(), permit.isSelected()));

        ticketField.setPromptText("Ticket ID (or click a red spot)");
        ticketField.setPrefWidth(220);
        Button exit = new Button("Exit");
        exit.setOnAction(e -> leave());

        Button report = new Button("Today's revenue");
        report.setOnAction(e -> message.setText(String.format(
                "Revenue today: GHS %.2f", service.dailyRevenue(LocalDate.now()))));

        TabPane floors = new TabPane();
        floors.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        for (Floor<ParkingSpot> floor : service.getLot().getFloors()) {
            GridPane grid = new GridPane();
            grid.setHgap(8);
            grid.setVgap(8);
            grid.setPadding(new Insets(10));
            int i = 0;
            for (ParkingSpot spot : floor.getSpots()) {
                Label cell = new Label();
                cell.setPrefSize(110, 60);
                cell.setOnMouseClicked(e ->
                        ticketField.setText(ticketIds.getOrDefault(spot, "")));
                cells.put(spot, cell);
                grid.add(cell, i % 5, i / 5);
                i++;
            }
            floors.getTabs().add(new Tab("Floor " + floor.getNumber(), grid));
        }

        bar.setPrefWidth(300);
        getChildren().addAll(
                new HBox(8, plate, type, permit, enter),
                new HBox(8, ticketField, exit, report),
                new HBox(8, bar, barText),
                new Label("Green = free, Orange = reserved, Red = occupied"),
                floors,
                message);
        refresh();
    }

    private void park(TextField plate, VehicleType type, boolean permit) {
        String number = plate.getText().trim();
        if (number.isEmpty()) {
            message.setText("Enter a license plate.");
            return;
        }
        Vehicle vehicle = switch (type) {
            case MOTORCYCLE -> new Motorcycle(number);
            case CAR -> new Car(number);
            case TRUCK -> new Truck(number);
        };
        service.park(vehicle, permit).ifPresentOrElse(t -> {
            ticketIds.put(t.getSpot(), t.getId());
            message.setText("Ticket " + t.getId() + " : spot " + t.getSpot().getId());
            plate.clear();
            refresh();
        }, () -> new Alert(Alert.AlertType.WARNING,
                "Lot full: no free spot for this vehicle.").showAndWait());
    }

    private void leave() {
        service.leave(ticketField.getText().trim()).ifPresentOrElse(t -> {
            ticketIds.remove(t.getSpot());
            message.setText(String.format("%s left. Fee: GHS %.2f",
                    t.getVehicle().getLicensePlate(), t.getFee()));
            ticketField.clear();
            refresh();
        }, () -> message.setText("Ticket not found."));
    }

    private void refresh() {
        cells.forEach((spot, cell) -> {
            boolean taken = spot.getStatus() == SpotStatus.OCCUPIED;
            String colour = taken ? "#e57373" : spot.isReserved() ? "#ffb74d" : "#81c784";
            cell.setText(spot.getId() + "\n" + spot.getSize()
                    + (spot.isHandicapped() ? "\nHandicapped" : ""));
            cell.setStyle("-fx-background-color: " + colour
                    + "; -fx-text-fill: black; -fx-padding: 5;");
        });
        long used = service.getLot().occupancyByFloor().values()
                .stream().mapToLong(Long::longValue).sum();
        bar.setProgress((double) used / cells.size());
        barText.setText(used + " of " + cells.size() + " spots occupied");
    }

    private static Lot<ParkingSpot> createLot() {
        List<Floor<ParkingSpot>> floors = new ArrayList<>();
        for (int f = 1; f <= 3; f++) {
            List<ParkingSpot> spots = new ArrayList<>();
            for (int i = 1; i <= 15; i++) {
                SpotSize size = i <= 5 ? SpotSize.COMPACT
                        : i <= 12 ? SpotSize.REGULAR : SpotSize.LARGE;
                spots.add(new ParkingSpot("F" + f + "-" + i, f, size, i == 12, i == 6));
            }
            floors.add(new Floor<>(f, spots));
        }
        return new Lot<>(floors);
    }
}