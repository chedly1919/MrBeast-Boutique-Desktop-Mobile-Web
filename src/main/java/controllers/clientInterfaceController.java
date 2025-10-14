package controllers;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import models.User;
import services.UserServices;
import utils.EncryptionUtils;
import utils.MyDataBase;
import utils.Session;


import java.awt.*;
import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class clientInterfaceController implements Initializable {

    @FXML
    private Label clientLabel;
    @FXML
    private Hyperlink signoutLink;
    @FXML
    private Circle clientProfilePic;
    @FXML
    private PasswordField setPasswordField;
    @FXML
    private PasswordField confirmPasswordField;
    @FXML
    private javafx.scene.control.TextField firstnameTextField;
    @FXML
    private javafx.scene.control.TextField lastnameTextField;
    @FXML
    private TextField usernameTextField;
    @FXML
    private TextField emailTextField;
    @FXML
    private TextField numberField;
    @FXML
    private Button editProfileButton;
    @FXML
    private Button imageButton;
    @FXML
    private Button saveButton;
    @FXML
    private Label imageLabel;
    @FXML
    private ImageView profileImageView;
    @FXML
    private ImageView productsIcon;
    @FXML
    private ImageView coursesIcon;
    @FXML
    private ImageView partnersIcon;
    @FXML
    private ImageView cartIcon;
    @FXML
    private Label valideditLabel;
    private User u;

    private UserServices userServices;
    //private User selectedUser;
    private File selectedFile;




    MyDataBase connectNow = new MyDataBase();
    Connection connectDB = connectNow.getconn();
    URL imageUrl;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        File productsFile = new File("target/classes/gym-equipment.png");
        Image productsImage = new Image(productsFile.toURI().toString());
        productsIcon.setImage(productsImage);
        File coursesFile = new File("target/classes/exercise.png");
        Image coursesImage = new Image(coursesFile.toURI().toString());
        coursesIcon.setImage(coursesImage);
        File partnersFile = new File("target/classes/group.png");
        Image partnersImage = new Image(partnersFile.toURI().toString());
        partnersIcon.setImage(partnersImage);
        File cartFile = new File("target/classes/shopping-cart.png");
        Image cartImage = new Image(cartFile.toURI().toString());
        cartIcon.setImage(cartImage);
        valideditLabel.setText("");

        userServices = new UserServices();
        u = userServices.getUserById_Account(Session.getAccount_id());//star AZIZ bech tekhedh user mel session

        // Instantiate UserServices
        userServices = new UserServices();

        clientLabel.setText(u.getUsername());
        signoutLink.setText("Sign out");
        try {
            imageUrl = new URL("http://localhost/images/"+u.getProfilePic());
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        javafx.scene.image.Image images = new Image(imageUrl.toString());
        clientProfilePic.setFill(new ImagePattern(images));
    }
    public void signoutOnAction(ActionEvent actionEvent) {
        try {
            // Close the current window
            Stage stage = (Stage) signoutLink.getScene().getWindow();
            stage.close();

            // Load the login.fxml file
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
            Parent root = loader.load();

            // Create a new stage for the login.fxml window
            Stage loginStage = new Stage();
            loginStage.setScene(new Scene(root));
            loginStage.setTitle("Login");

            // Show the login.fxml window
            loginStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void initData(User user) throws MalformedURLException {
        URL imageUrl;
        // Populate the form fields with selected user's data
        firstnameTextField.setText(u.getFirstname());
        lastnameTextField.setText(u.getLastname());
        usernameTextField.setText(u.getUsername());
        emailTextField.setText(u.getEmail());
        setPasswordField.setText(u.getPassword());
        confirmPasswordField.setText(u.getPassword());
        numberField.setText(u.getNumber());
        imageLabel.setText(user.getProfilePic());

        try {
            imageUrl = new URL("http://localhost/images/"+user.getProfilePic());
            System.out.println(imageUrl);
            Image images = new Image(imageUrl.toString());
            profileImageView.setImage(images);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void saveButtonOnAction(ActionEvent actionEvent) {
        // Validate input fields
        if (!validateFields()) {
            return; // Exit the method if validation fails
        }

        // Continue with the rest of the method as before
        u.setFirstname(firstnameTextField.getText());
        u.setLastname(lastnameTextField.getText());
        u.setUsername(usernameTextField.getText());
        u.setEmail(emailTextField.getText());
        u.setPassword(setPasswordField.getText());
        u.setPassword(confirmPasswordField.getText());
        u.setProfilePic(imageLabel.getText());
        u.setNumber(numberField.getText());
        // Get database connection
        Connection connectDB = MyDataBase.getInstance().getconn();
        String htdocsPath = "C:/xampp/htdocs/images/";
        File destinationFile = new File(htdocsPath + imageLabel.getText().replaceAll("\\s", ""));
        if(selectedFile!=null){
            try (InputStream in = new FileInputStream(selectedFile);
                 OutputStream out = new FileOutputStream(destinationFile)) {
                byte[] buf = new byte[8192];
                int length;
                while ((length = in.read(buf)) > 0) {
                    out.write(buf, 0, length);
                }} catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }

        // Update user data in the database
        try {
            UserServices userServices = new UserServices(); // Instantiate UserServices
            userServices.updateUser(connectDB, u); // Update user data

            // Close the update window
            //Stage stage = (Stage) saveButton.getScene().getWindow();
            //stage.close();

            // Load the crud.fxml file
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/clientInterface.fxml"));
            Parent root = loader.load();

            // Create a new stage for the crud.fxml window
            Stage crudStage = new Stage();
            crudStage.setScene(new Scene(root));
            crudStage.setTitle("CRUD Interface");

            // Show the crud.fxml window
            crudStage.show();
        } catch (SQLException | IOException e) {
            e.printStackTrace();
            // Handle any exceptions
        }
    }

    private boolean validateFields() {
        String firstname = firstnameTextField.getText();
        String lastname = lastnameTextField.getText();
        String username = usernameTextField.getText();
        String email = emailTextField.getText();
        String setPassword = setPasswordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String number = numberField.getText();


        // Check if any fields are empty
        if (firstname.isEmpty() || lastname.isEmpty() || username.isEmpty() ||
                email.isEmpty() || number.isEmpty() || setPassword.isEmpty() || confirmPassword.isEmpty()) {
            valideditLabel.setText("Please fill in all fields");
            return false;
        }

        // Check if passwords match
        if (!setPassword.equals(confirmPassword)) {
            valideditLabel.setText("Passwords do not match");
            return false;
        }

        // Check password length
        if (setPassword.length() < 8) {
            valideditLabel.setText("Password must be at least 8 characters long");
            return false;
        }

        // Check password complexity
        if (!isPasswordComplex(setPassword)) {
            valideditLabel.setText("Password must contain at least one uppercase letter, one lowercase letter, and one digit");
            return false;
        }

        // Validate email format
        if (!isValidEmail(email)) {
            valideditLabel.setText("Invalid email address");
            return false;
        }

        // Clear error message if validation passes
        valideditLabel.setText("");
        return true;
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailRegex);
    }

    private boolean isPasswordComplex(String password) {
        // Password must contain at least one uppercase letter, one lowercase letter, and one digit
        return password.matches(".*[A-Z].*") && password.matches(".*[a-z].*") && password.matches(".*\\d.*");
    }



    @FXML
    private void imageOnMouseClicked(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Image File");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.JPG", "*.gif"));
        fileChooser.setInitialDirectory(new File(System.getProperty("user.home")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        selectedFile = fileChooser.showOpenDialog(stage);
        if (selectedFile != null) {
            //maj
            imageLabel.setText(selectedFile.getName().replaceAll("\\s", ""));
            try {
                Image images = new Image("file:"+selectedFile.getPath().toString());
                profileImageView.setImage(images);
                System.out.println(selectedFile.getPath().toString());
            } catch (Exception ex) {
                System.out.println(ex);
            }

        }
    }

    @FXML
    public void editProfileOnAction(ActionEvent actionEvent) {
        try {
            // Close the current window
            //Stage stage = (Stage) editProfileButton.getScene().getWindow();
            //stage.close();

            // Load the clientInterface.fxml file
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/clientInterface.fxml"));
            Parent root = loader.load();

            // Get the controller associated with the clientInterface.fxml
            clientInterfaceController clientController = loader.getController();

            // Pass the selected user's data to the clientController
            System.out.println(u);
            clientController.initData(u);

            // Create a new stage for the clientInterface.fxml window
            Stage clientStage = new Stage();
            clientStage.setScene(new Scene(root));
            clientStage.setTitle("Client Interface");

            // Show the clientInterface.fxml window
            clientStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}