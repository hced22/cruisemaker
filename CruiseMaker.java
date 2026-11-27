import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.io.FileInputStream;

/**
 * JavaFX desktop application for booking Caribbean cruises.
 * Supports ship selection with interactive image/deck previews, date
 * validation,
 * activity add-ons, and automated trip cost calculation.
 */

public class CruiseMaker extends Application {
   public static void main(String[] args) {
      launch(args);
   }

   // Helper method to load ship images from the images folder
   private void loadShipImages(ImageView shipImage, ImageView shipLayout, String shipName) {
      try (FileInputStream shipStream = new FileInputStream("images/" + shipName + "_ship.jpg");
            FileInputStream layoutStream = new FileInputStream("images/" + shipName + "_layout.jpg")) {
         shipImage.setImage(new Image(shipStream));
         shipLayout.setImage(new Image(layoutStream));
      } catch (Exception e) {
         // Clear views if image assets are missing
         shipImage.setImage(null);
         shipLayout.setImage(null);
      }
   }

   @Override
   public void start(Stage primaryStage) throws Exception {
      // Ship prices per person per night
      final double ABSTRACTION_PRICE = 200.0;
      final double POLYMORPHISM_PRICE = 275.0;
      final double ENCAPSULATION_PRICE = 350.0;
      final double INHERITANCE_PRICE = 425.0;

      // Activity price per person
      final double ACTIVITY_PRICE = 50.0;

      // SHIP SELECTION

      Label shipLabel = new Label("Select a Ship:");
      shipLabel.setFont(Font.font(14));

      ToggleGroup shipGroup = new ToggleGroup();

      RadioButton abstractionBtn = new RadioButton("S.S. Abstraction");
      RadioButton polymorphismBtn = new RadioButton("S.S. Polymorphism");
      RadioButton encapsulationBtn = new RadioButton("S.S. Encapsulation");
      RadioButton inheritanceBtn = new RadioButton("S.S. Inheritance");

      abstractionBtn.setToggleGroup(shipGroup);
      polymorphismBtn.setToggleGroup(shipGroup);
      encapsulationBtn.setToggleGroup(shipGroup);
      inheritanceBtn.setToggleGroup(shipGroup);

      abstractionBtn.setSelected(true);

      VBox shipRadioBox = new VBox(5, abstractionBtn, polymorphismBtn,
            encapsulationBtn, inheritanceBtn);

      ImageView shipImage = new ImageView();
      ImageView shipLayout = new ImageView();

      shipImage.setFitWidth(250);
      shipImage.setFitHeight(180);
      shipImage.setPreserveRatio(true);
      shipImage.setStyle("-fx-cursor: hand;");
      shipLayout.setFitWidth(250);
      shipLayout.setFitHeight(180);
      shipLayout.setPreserveRatio(true);
      shipLayout.setStyle("-fx-cursor: hand;");

      HBox imageBox = new HBox(10, shipImage, shipLayout);

      // Update images when a different ship is selected
      shipGroup.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
         if (newVal == abstractionBtn)
            loadShipImages(shipImage, shipLayout, "CarnivalCelebration");
         else if (newVal == polymorphismBtn)
            loadShipImages(shipImage, shipLayout, "IconOfTheSeas");
         else if (newVal == encapsulationBtn)
            loadShipImages(shipImage, shipLayout, "NorwegianPrima");
         else if (newVal == inheritanceBtn)
            loadShipImages(shipImage, shipLayout, "NorwegianViva");
      });

      // Open a larger version of the ship image when clicked
      shipImage.setOnMouseClicked(event -> {
         if (shipImage.getImage() != null) {
            ImageView largeImage = new ImageView(shipImage.getImage());
            largeImage.setFitWidth(600);
            largeImage.setFitHeight(450);
            largeImage.setPreserveRatio(true);

            VBox largeImageBox = new VBox(largeImage);
            largeImageBox.setPadding(new Insets(10));

            Stage imageStage = new Stage();
            imageStage.setTitle("Ship Image");
            imageStage.setScene(new Scene(largeImageBox));
            imageStage.show();
         }
      });

      // Open a larger version of the layout image when clicked
      shipLayout.setOnMouseClicked(event -> {
         if (shipLayout.getImage() != null) {
            ImageView largeImage = new ImageView(shipLayout.getImage());
            largeImage.setFitWidth(450);
            largeImage.setFitHeight(600);
            largeImage.setPreserveRatio(true);

            VBox largeImageBox = new VBox(largeImage);
            largeImageBox.setPadding(new Insets(20));

            Stage imageStage = new Stage();
            imageStage.setTitle("Deck Layout");
            imageStage.setScene(new Scene(largeImageBox));
            imageStage.show();
         }
      });

      HBox shipBodyBox = new HBox(40, shipRadioBox, imageBox);
      VBox shipSection = new VBox(10, shipLabel, shipBodyBox);

      // DATE PICKERS

      Label departureDateLabel = new Label("Departure Date:");
      Label arrivalDateLabel = new Label("Arrival Date:");

      DatePicker departurePicker = new DatePicker();
      DatePicker arrivalPicker = new DatePicker();

      Label dateWarningLabel = new Label("");
      dateWarningLabel.setTextFill(Color.RED);

      VBox departureBox = new VBox(5, departureDateLabel, departurePicker);
      VBox arrivalBox = new VBox(5, arrivalDateLabel, arrivalPicker);
      HBox dateBox = new HBox(20, departureBox, arrivalBox);

      // Check if arrival date is before departure date
      arrivalPicker.valueProperty().addListener((obs, oldVal, newVal) -> {
         if (newVal != null && departurePicker.getValue() != null) {
            if (newVal.isBefore(departurePicker.getValue()))
               dateWarningLabel.setText("Warning: Arrival date cannot be before departure date.");
            else
               dateWarningLabel.setText("");
         }
      });

      // ACTIVITIES

      Label activitiesLabel = new Label("Activities ($50 per person each):");
      activitiesLabel.setFont(Font.font(14));

      CheckBox snorkelingBox = new CheckBox("Snorkeling");
      CheckBox rockClimbingBox = new CheckBox("Rock Climbing");
      CheckBox kayakingBox = new CheckBox("Kayaking");
      CheckBox zipLineBox = new CheckBox("Zip Line");
      CheckBox scubaDivingBox = new CheckBox("Scuba Diving");

      VBox activitiesBox = new VBox(5, activitiesLabel,
            snorkelingBox, rockClimbingBox,
            kayakingBox, zipLineBox, scubaDivingBox);

      // PASSENGERS COMBOBOX

      Label passengersLabel = new Label("Number of Passengers:");
      passengersLabel.setFont(Font.font(14));

      ComboBox<Integer> passengersComboBox = new ComboBox<>();
      passengersComboBox.getItems().addAll(1, 2, 3, 4);
      passengersComboBox.setValue(1);

      VBox passengersBox = new VBox(5, passengersLabel, passengersComboBox);

      HBox activitiesPassengersBox = new HBox(40, activitiesBox, passengersBox);

      // PASSENGER INFORMATION

      Label passengerInfoLabel = new Label("Passenger Information:");
      passengerInfoLabel.setFont(Font.font(14));

      TextField nameField = new TextField();
      TextField addressField = new TextField();
      TextField phoneField = new TextField();
      TextField emailField = new TextField();

      nameField.setPromptText("Full Name");
      addressField.setPromptText("Address");
      phoneField.setPromptText("Phone Number");
      emailField.setPromptText("Email Address");

      VBox passengerInfoBox = new VBox(5, passengerInfoLabel,
            nameField, addressField,
            phoneField, emailField);

      // TOTAL AND ORDER

      Label totalLabel = new Label("Total: $0.00");
      totalLabel.setFont(Font.font(16));

      Label confirmationLabel = new Label("");
      confirmationLabel.setTextFill(Color.GREEN);
      confirmationLabel.setFont(Font.font(14));

      Button orderButton = new Button("Order");

      orderButton.setOnAction(event -> {
         double shipPrice = 0;
         int days = 0;
         int passengers = passengersComboBox.getValue();

         // Get ship price based on selection
         if (abstractionBtn.isSelected())
            shipPrice = ABSTRACTION_PRICE;
         else if (polymorphismBtn.isSelected())
            shipPrice = POLYMORPHISM_PRICE;
         else if (encapsulationBtn.isSelected())
            shipPrice = ENCAPSULATION_PRICE;
         else if (inheritanceBtn.isSelected())
            shipPrice = INHERITANCE_PRICE;

         // Calculate number of days between departure and arrival
         if (departurePicker.getValue() != null && arrivalPicker.getValue() != null) {
            if (!arrivalPicker.getValue().isBefore(departurePicker.getValue())) {
               days = (int) (arrivalPicker.getValue().toEpochDay() -
                     departurePicker.getValue().toEpochDay());
            }
         }

         // Count selected activities
         int activityCount = 0;
         if (snorkelingBox.isSelected())
            activityCount++;
         if (rockClimbingBox.isSelected())
            activityCount++;
         if (kayakingBox.isSelected())
            activityCount++;
         if (zipLineBox.isSelected())
            activityCount++;
         if (scubaDivingBox.isSelected())
            activityCount++;

         // Calculate and display total
         double total = (shipPrice * days * passengers) +
               (activityCount * ACTIVITY_PRICE * passengers);

         totalLabel.setText("Total: $" + String.format("%.2f", total));
         confirmationLabel.setText("Your cruise has been reserved! Bon voyage!");
      });

      VBox mainLayout = new VBox(15,
            shipSection,
            new Separator(),
            dateBox,
            dateWarningLabel,
            new Separator(),
            activitiesPassengersBox,
            new Separator(),
            passengerInfoBox,
            new Separator(),
            totalLabel,
            orderButton,
            confirmationLabel);

      mainLayout.setPadding(new Insets(20));

      ScrollPane scrollPane = new ScrollPane(mainLayout);
      scrollPane.setFitToWidth(true);

      Scene scene = new Scene(scrollPane, 520, 650);
      primaryStage.setTitle("CruiseMaker - Caribbean Cruise Booking");
      primaryStage.setScene(scene);
      primaryStage.show();

      loadShipImages(shipImage, shipLayout, "CarnivalCelebration");
   }
}