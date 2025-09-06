package controller;

import Interfaces.CartUpdateListener;
import db.DBConnection;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import dto.*;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;
import service.ServiceFactory;
import service.custom.*;
import util.ServiceType;
import util.crudUtil;
import javafx.geometry.Insets;

import javafx.scene.image.Image;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.*;
import java.util.Date;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static controller.ProductCardController.cartItemList;

public class OrderFormController implements Initializable, CartUpdateListener {

    public StackPane mainPane;
    public Label lblUserID;
    public TextField txtUserName;
    public TextField txtUserEmail;
    public TextField txtUserPhoneNo;
    public TextField txtUserAddress;
    public TextField txtUserNIC;
    public ComboBox<String> combUserGender;
    public DatePicker datePickerDOB;

    public TableView tblUser;

    public TableColumn colUserID;
    public TableColumn colUserName;
    public TableColumn colUserEmail;
    public TableColumn colUserPhoneNumber;
    public TableColumn colUserAddress;
    public TableColumn colUserNIC;
    public TableColumn colUserDOB;
    public TableColumn colUserGender;
    public TextField txtSearch;

    public AnchorPane userPane;
    public AnchorPane dashboardPane;
    public AnchorPane mainWindowPane;
    public AnchorPane itemPane;

    public TextField txtProductID;
    public TextField txtProductName;
    public ComboBox combProductCategory;
    public TextField txtProductUnitPrice;
    public TextField txtProductTotalUnits;
    public DatePicker dateProductDate;
    public TextField txtProductTime;
    public TextField txtSupplierID;
    public AnchorPane imgProduct;

    public TableView tblProduct;

    public TableColumn colProductID;
    public TableColumn colProductName;
    public TableColumn colProductCategory;
    public TableColumn colProductUnitPrice;
    public TableColumn colProductTotalUnits;
    public TableColumn colProductDate;
    public TableColumn colProductTime;
    public TableColumn colSupplierIDatTBLSupplierID;
    public ImageView productImageView;
    public GridPane productGridPane;

    public TableColumn colCartProductName;
    public TableColumn colCartProductUnitPrice;
    public TableColumn colCartProductQty;
    public TableColumn colCartProductPrice;
    public TableView tblCart;
    public TableColumn colCartProductDelete;
    public TextField txtTotal;
    public TextField txtBalance;
    public TextField txtAmount;
    public Label lblFinalTotal;
    public Label lblTotal;
    public Label lblBalance;

    public Label lblSupplierID;
    public TextField txtSupplierName;
    public TextField txtSupplierCompany;
    public TextField txtSupplierEmail;
    public TextArea txtSupplierItems;
    public TextField txtSupplierPhoneNo;

    public AnchorPane supplierPane;
    public TableView tblSupplier;
    public TableColumn colSupplierID;
    public TableColumn colSupplierName;
    public TableColumn colSupplierCompany;
    public TableColumn colSupplierEmail;
    public TableColumn colSupplierPhoneNo;
    public TableColumn colSupplierItemDetails;
    public TableColumn colUserPost;
    public TextField txtUserPost;

    public Label lblOrderID1;
    public Label lblOrderDate1;
    public Label lblOrderTime1;
    public Label lblTotal1;
    public Label lblCash1;
    public Label lblBallance1;
    public Label lblNoOfProducts1;

    public AnchorPane confirmOrderPain;
    public TextField txtCustomerID1;
    public TextField txtCustomerEmail1;
    public TableColumn<CartProduct, Number> colNo1;
    public TableColumn colProductID1;
    public TableColumn colProductName1;
    public TableColumn colQTY1;
    public TableColumn colUnitPrice1;
    public TableColumn colSubTotal1;

    public TableView tblConfirmOrder;

    public TextField txtAccountID;
    public TextField txtAccountName;
    public TextField txtAccountUserName;
    public TextField txtAccountRole;
    public PasswordField txtAccountPassword;
    public TableView tblAccountData;
    public TableColumn colAccountID;
    public TableColumn colAccountName;
    public TableColumn colAccountUserName;
    public TableColumn colAccountPassword;
    public TableColumn colAccountRole;
    public ComboBox cmbEmpID;
    public AnchorPane AccountPane;
    public RadioButton radioAdmin;
    public RadioButton radioUser;
    public ToggleGroup roleToggleGroup;

    public Label lblRole;
    public Label lblID;
    public Label lblName;
    public Label lblIDandName;
    public LineChart lineChartDailySale;
    public BarChart barChartDailySale;
    public PieChart pieChartProductCategory;
    public BarChart barChartUserGender;
    public LineChart lineChartDailyCustomer;

    public AnchorPane customerDashboardPane;
    public AnchorPane productDashboardPane;
    public AnchorPane orderDashboardPane;
    public AnchorPane employeeDashboardPane;
    public AnchorPane leftAdminPane;
    public AnchorPane leftUserPane1;
    public Button btnAccount;
    public Button btnEmployee;
    public Button btnSupplier;
    public AnchorPane rootPane;
    public VBox vBoxAccount;
    public AnchorPane rootAccountPane;
    public Button btnConfirmOrder;

    ProductService productService = ServiceFactory.getInstance().getServiceType(ServiceType.PRODUCT);
    UserService userService = ServiceFactory.getInstance().getServiceType(ServiceType.USER);
    AccountService accountService = ServiceFactory.getInstance().getServiceType(ServiceType.ACCOUNT);
    SupplierService supplierService = ServiceFactory.getInstance().getServiceType(ServiceType.SUPPLIER);
    OrderService orderService = ServiceFactory.getInstance().getServiceType(ServiceType.ORDER);
    OrderDetailsService orderDetailsService = ServiceFactory.getInstance().getServiceType(ServiceType.ORDERDETAILS);

    private boolean isRecordSearched = false;
    private int maxColumns = 3;

    public void btnSignOutOnAction(ActionEvent actionEvent) {
        ((Stage) mainPane.getScene().getWindow()).close();
        try {
            Stage stage = new Stage();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/login_form.fxml"))));
            stage.setTitle("Login");
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String generateNextUserID() {
        try {
            return userService.nextUserID();
        } catch (SQLException e) {
            e.printStackTrace();
            // fallback in case of error
            return "U001";
        }
    }


    public String initializeID() {
        return ("UserID : "+generateNextUserID());
    }

    List<Product> demoProducts = loadFromDatabase();




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadUserTable();
        loadProductTable();
        loadSupplierTable();
        loadAccountTable();
        lblUserID.setText(initializeID());
        lblSupplierID.setText(initializeSupplierID());
        combUserGender.setItems(FXCollections.observableArrayList("Male", "Female", "Other"));
        combUserGender.setPromptText("Select gender");

        combProductCategory.setItems(FXCollections.observableArrayList("Men", "Women", "Kids","Other"));
        combProductCategory.setPromptText("Select Category");


        setupResponsiveGrid();

        loadCartTable();

        lblTotal.setText("Rs.0.00 " );
        lblBalance.setText("Rs.0.00 " );

        initializeRadio();
        loadDailySalesData();
        loadMonthlySalesToBarChart();
        loadProductCategoryPieChart();
        loadUserGenderBarChart();
        loadDailyCustomerCountData();
    }



    private List<Product> loadFromDatabase() {

        List<Product> productList = new ArrayList<>();
        try {
            productList = productService.getAllProduct();
            }
        catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load products from database.").show();
        }
        return productList;
    }


    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");
    }

    private boolean isValidPhoneNumber(String phone) {
        return phone.matches("0\\d{9}"); // starts with 0, followed by 9 digits
    }


    public void btnAddUserOnAction(ActionEvent actionEvent) {
        String userID = lblUserID.getText().replace("UserID : ", "");
        String userName = txtUserName.getText();
        String userEmail = txtUserEmail.getText();
        String userPhoneNo = txtUserPhoneNo.getText();
        String userAddress = txtUserAddress.getText();
        String userNIC = txtUserNIC.getText();
        String userGender = combUserGender.getValue();
        String userDOB = String.valueOf(datePickerDOB.getValue());
        String userPost = txtUserPost.getText();

        if (userName.isEmpty() || userEmail.isEmpty() || userPhoneNo.isEmpty() || userAddress.isEmpty() || userNIC.isEmpty() ||userGender == null || userDOB == null || userDOB.isEmpty() || userPost.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }

        if (!isValidEmail(userEmail)) {
            new Alert(Alert.AlertType.ERROR, "Invalid email format!").show();
            return;
        }

        if (!isValidPhoneNumber(userPhoneNo)) {
            new Alert(Alert.AlertType.ERROR, "Invalid phone number! Must be 10 digits and start with 0.").show();
            return;
        }


        try {

            boolean isExist = userService.isUserExcist(userNIC);

            if (isExist) {
                new Alert(Alert.AlertType.WARNING, "User is already exists! or NIC is duplicated.").show();
                return;
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
            return;
        }

        User newUser = new User(userID, userName, userEmail, userPhoneNo, userAddress,userNIC, userGender, userDOB, userPost);

        try {
            boolean isAdded = userService.addUser(newUser);

            if (isAdded) {
                new Alert(Alert.AlertType.INFORMATION, "Customer added successfully!").show();
                loadUserTable();   // Optional: reload the table view
                clearUserFields(); // Optional: clear input fields
                initializeID();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to add customer.").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    private void loadUserTable() {
        try {
            List<User> allUserList = userService.getAllUser();

            tblUser.setItems(FXCollections.observableArrayList(allUserList));

            colUserID.setCellValueFactory(new PropertyValueFactory<>("userID"));
            colUserName.setCellValueFactory(new PropertyValueFactory<>("userName"));
            colUserEmail.setCellValueFactory(new PropertyValueFactory<>("userEmail"));
            colUserPhoneNumber.setCellValueFactory(new PropertyValueFactory<>("userPhoneNo"));
            colUserAddress.setCellValueFactory(new PropertyValueFactory<>("userAddress"));
            colUserNIC.setCellValueFactory(new PropertyValueFactory<>("userNIC"));
            colUserGender.setCellValueFactory(new PropertyValueFactory<>("userGender"));
            colUserDOB.setCellValueFactory(new PropertyValueFactory<>("userDob"));
            colUserPost.setCellValueFactory(new PropertyValueFactory<>("userPost"));

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load users qwe: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    private void clearUserFields() {
        lblUserID.setText("");
        lblUserID.setText(initializeID());
        txtUserName.clear();
        txtUserEmail.clear();
        txtUserPhoneNo.clear();
        txtUserAddress.clear();
        txtUserNIC.clear();
        combUserGender.getSelectionModel().clearSelection();
        combUserGender.setPromptText("Select gender");
        datePickerDOB.setValue(null);
        txtUserPost.clear();
    }

    public void btnRemoveUserOnAction(ActionEvent actionEvent) {
        String deleteText = txtSearch.getText();

        if (deleteText.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter a value in the search box and search the record first!").show();
            return;
        }

        if (!isRecordSearched) {
            new Alert(Alert.AlertType.WARNING, "Please search the record before attempting to delete!").show();
            return;
        }

        // Confirmation Alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this record?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Delete Confirmation");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isEmpty() || result.get() != ButtonType.YES) {
            return;
        }

        try {
            boolean isDeleted = userService.deleteUserById(deleteText);

            if (isDeleted) {
                System.out.println("User deleted successfully.");
                new Alert(Alert.AlertType.INFORMATION, "User deleted successfully!").show();
                loadUserTable();
                clearUserFields();
            } else {
                System.out.println("User deletion failed.");
                new Alert(Alert.AlertType.WARNING, "User not found or deletion failed.").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    public void btnEditUserOnAction(ActionEvent actionEvent) {
        if (!isRecordSearched) {
            new Alert(Alert.AlertType.WARNING, "Please search the record before attempting to update!").show();
            return;
        }

        // Confirmation Alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to update this record?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Update Confirmation");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isEmpty() || result.get() != ButtonType.YES) {
            return; // User clicked No or closed dialog
        }

        String userID = lblUserID.getText().replace("UserID : ", "");
        String userName = txtUserName.getText();
        String userEmail = txtUserEmail.getText();
        String userPhoneNo = txtUserPhoneNo.getText();
        String userAddress = txtUserAddress.getText();
        String userNIC = txtUserNIC.getText();
        String userGender = combUserGender.getValue();
        String userDOB = String.valueOf(datePickerDOB.getValue());
        String userPost = txtUserPost.getText();

        if (userName.isEmpty() || userEmail.isEmpty() || userPhoneNo.isEmpty() || userAddress.isEmpty() || userNIC.isEmpty() ||userGender == null || userDOB == null || userDOB.isEmpty() || userPost.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }


        if (!isValidEmail(userEmail)) {
            new Alert(Alert.AlertType.ERROR, "Invalid email format!").show();
            return;
        }

        if (!isValidPhoneNumber(userPhoneNo)) {
            new Alert(Alert.AlertType.ERROR, "Invalid phone number! Must be 10 digits and start with 0.").show();
            return;
        }



        User updatedUser = new User(userID, userName, userEmail, userPhoneNo, userAddress,userNIC, userGender, userDOB, userPost);

        try {
            boolean isUpdated = userService.updateUser(updatedUser);

            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Customer Updated successfully!").show();
                loadUserTable();   // Optional: reload the table view
                clearUserFields(); // Optional: clear input fields
                initializeID();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update customer.").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    private void populateField(User user){
        lblUserID.setText(user.getUserID());
        txtUserName.setText(user.getUserName());
        txtUserEmail.setText(user.getUserEmail());
        txtUserPhoneNo.setText(user.getUserPhoneNo());
        txtUserAddress.setText(user.getUserAddress());
        txtUserNIC.setText(user.getUserNIC());
        combUserGender.setValue(user.getUserGender());
        datePickerDOB.setValue(LocalDate.parse(user.getUserDob()));
        txtUserPost.setText(user.getUserPost());

    }

    private void populateProductField(Product product) {
        txtProductID.setText(product.getProductID());
        txtProductName.setText(product.getProductName());
        combProductCategory.setValue(product.getProductCategory());
        txtProductUnitPrice.setText(String.valueOf(product.getProductUnitPrice()));
        txtProductTotalUnits.setText(String.valueOf(product.getProductTotalUnits()));
        txtSupplierID.setText(product.getSupplierID());


        // Set image to ImageView
        String imagePath = product.getProductImgPath();
        if (imagePath != null && !imagePath.isEmpty()) {
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                Image image = new Image(imageFile.toURI().toString());
                productImageView.setImage(image);
            } else {
                productImageView.setImage(null); // or a default placeholder
                System.err.println("Image file not found: " + imagePath);
            }
        } else {
            productImageView.setImage(null); // or a default placeholder
        }
    }

    private void populateSupplierField(Supplier supplier) {
        lblSupplierID.setText(supplier.getSupplierID());
        txtSupplierName.setText(supplier.getSupplierName());
        txtSupplierCompany.setText(supplier.getSupplierCompany());
        txtSupplierEmail.setText(supplier.getSupplierEmail());
        txtSupplierPhoneNo.setText(supplier.getSupplierPhoneNo());
        txtSupplierItems.setText(supplier.getSupplierItemDiscription());
    }

    private void populateAccountField(Account account) {
        txtAccountID.setText(account.getUserID());
        txtAccountName.setText(account.getUserName());
        txtAccountUserName.setText(account.getUserEmail());
        txtAccountPassword.setText(account.getUserPassword());

        String role = account.getUserRole(); // Assuming getRole() returns "Admin" or "User"

        if (role != null) {
            if (role.equalsIgnoreCase("Admin")) {
                roleToggleGroup.selectToggle(radioAdmin);
            } else if (role.equalsIgnoreCase("User")) {
                roleToggleGroup.selectToggle(radioUser);
            } else {
                roleToggleGroup.selectToggle(null); // fallback
            }
        } else {
            roleToggleGroup.selectToggle(null);
        }
    }




    public void btnSearchOnAction(ActionEvent actionEvent) {
        String searchText=txtSearch.getText();

        if (searchText.isEmpty()){
            new Alert(Alert.AlertType.WARNING, "Please enter a value to search!").show();
            isRecordSearched = false;
            return;
        }


        try {
            if (userPane.isVisible()) {
                User searchUser = userService.searchUserById(searchText);

                if (searchUser != null) {
                    new Alert(Alert.AlertType.INFORMATION, "User found successfully.").show();
                    System.out.println("User found successfully.");

                    populateField(searchUser);
                    isRecordSearched = true;
                }

                else {
                    System.out.println("Customer not found.");
                    new Alert(Alert.AlertType.INFORMATION, "Customer not found").show();
                    isRecordSearched = false;
                }
            }

            if (itemPane.isVisible()) {
                Product searchProduct = productService.searchProductById(searchText);

                if (searchProduct != null) {
                    new Alert(Alert.AlertType.INFORMATION, "Product found successfully.").show();
                    System.out.println("Product found successfully.");

                    populateProductField(searchProduct);
                    isRecordSearched = true;
                }

                else {
                    System.out.println("Product not found.");
                    new Alert(Alert.AlertType.INFORMATION, "Product not found").show();
                    isRecordSearched = false;
                }
            }

            if (supplierPane.isVisible()) {
                Supplier searchSupplier = supplierService.searchSupplierById(searchText);

                if (searchSupplier != null) {
                    new Alert(Alert.AlertType.INFORMATION, "Supplier found successfully.").show();
                    System.out.println("Supplier found successfully.");

                    populateSupplierField(searchSupplier);
                    isRecordSearched = true;
                }
                else {
                    System.out.println("Supplier not found.");
                    new Alert(Alert.AlertType.INFORMATION, "Supplier not found").show();
                    isRecordSearched = false;
                }
            }

            if (AccountPane.isVisible()) {

                Account searchAccount = accountService.searchAccountById(searchText);

                if (searchAccount!= null) {
                    new Alert(Alert.AlertType.INFORMATION, "Account found successfully.").show();
                    System.out.println("Account found successfully.");

                    populateAccountField(searchAccount);
                    isRecordSearched = true;
                }

                else {
                    System.out.println("Account not found.");
                    new Alert(Alert.AlertType.INFORMATION, "Account not found").show();
                    isRecordSearched = false;
                }
            }


        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
            isRecordSearched = false;
            return;
        }
    }




    public void btnClearUserOnAction(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Do you really want to clear all fields?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Confirm Clear");
        alert.setHeaderText("Clear User Form");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            clearUserFields();
        }
    }

    public void btnUserOnAction(ActionEvent actionEvent) {
        userPane.setVisible(true);
        dashboardPane.setVisible(false);
        mainWindowPane.setVisible(false);
        itemPane.setVisible(false);
        supplierPane.setVisible(false);
        confirmOrderPain.setVisible(false);
    }

    public void btnDashboardOnAction(ActionEvent actionEvent) {
        userPane.setVisible(false);
        dashboardPane.setVisible(true);
        mainWindowPane.setVisible(false);
        itemPane.setVisible(false);
        supplierPane.setVisible(false);
        confirmOrderPain.setVisible(false);
        AccountPane.setVisible(false);
    }

    public void btnMainWindowOnAction(ActionEvent actionEvent) {
        userPane.setVisible(false);
        dashboardPane.setVisible(false);
        mainWindowPane.setVisible(true);
        itemPane.setVisible(false);
        supplierPane.setVisible(false);
        confirmOrderPain.setVisible(false);
        AccountPane.setVisible(false);
        loadDailySalesData();
    }

    public void btnItemOnAction(ActionEvent actionEvent) {
        userPane.setVisible(false);
        dashboardPane.setVisible(false);
        mainWindowPane.setVisible(false);
        supplierPane.setVisible(false);
        itemPane.setVisible(true);
        confirmOrderPain.setVisible(false);
        AccountPane.setVisible(false);
    }

    public void btnSupplierOnAction(ActionEvent actionEvent) {
        userPane.setVisible(false);
        dashboardPane.setVisible(false);
        mainWindowPane.setVisible(false);
        itemPane.setVisible(false);
        supplierPane.setVisible(true);
        confirmOrderPain.setVisible(false);
        AccountPane.setVisible(false);
    }

    public void btnAccountsOnAction(ActionEvent actionEvent) {
        userPane.setVisible(false);
        dashboardPane.setVisible(false);
        mainWindowPane.setVisible(false);
        itemPane.setVisible(false);
        supplierPane.setVisible(false);
        confirmOrderPain.setVisible(false);
        AccountPane.setVisible(true);
    }


    private String productImgPath;

    public void btnAddProductOnAction(ActionEvent actionEvent) {
        String productID = txtProductID.getText();
        String productName = txtProductName.getText();
        String productCategory = combProductCategory.getValue() != null ? combProductCategory.getValue().toString() : "";
        String stringProductUnitPrice = txtProductUnitPrice.getText();
        String stringProductTotalUnits = txtProductTotalUnits.getText();
        String supplierID=txtSupplierID.getText();


        if (productID.isEmpty() || productName.isEmpty() || productCategory.isEmpty() || stringProductUnitPrice.isEmpty() || stringProductTotalUnits.isEmpty() || supplierID.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }

        if (productImageView.getImage() == null) {
            new Alert(Alert.AlertType.WARNING, "Please upload a product image!").show();
            return;
        }

        double productUnitPrice;
        int productTotalUnits;

        try {
            productUnitPrice = Double.parseDouble(stringProductUnitPrice);
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.WARNING, "Unit price must be a number!").show();
            return;
        }

        try {
            productTotalUnits = Integer.parseInt(stringProductTotalUnits);
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.WARNING, "Total units must be a number!").show();
            return;
        }


        try {
            boolean isProductExcist = productService.isProductExcist(productID);
            if (isProductExcist) {
                new Alert(Alert.AlertType.WARNING, "Product is already exists!").show();
                return;
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
            return;
        }

        Product newProduct = new Product(productID, productName, productCategory, productUnitPrice, productTotalUnits,productImgPath,supplierID);

        try {
            boolean isAdded = productService.addProduct(newProduct);

            if (isAdded) {
                setupResponsiveGrid();
                new Alert(Alert.AlertType.INFORMATION, "Product added successfully!").show();
                loadProductTable();
                clearProductFields();

            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to add Product.").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    private void loadProductTable() {
        try {
            List<Product> allProductList = productService.getAllProduct();


            tblProduct.setItems(FXCollections.observableArrayList(allProductList));

            colProductID.setCellValueFactory(new PropertyValueFactory<>("productID"));
            colProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
            colProductCategory.setCellValueFactory(new PropertyValueFactory<>("productCategory"));
            colProductUnitPrice.setCellValueFactory(new PropertyValueFactory<>("productUnitPrice"));
            colProductTotalUnits.setCellValueFactory(new PropertyValueFactory<>("productTotalUnits"));
            colSupplierIDatTBLSupplierID.setCellValueFactory((new PropertyValueFactory<>("supplierID")));

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load products: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }


    public void btnUpdateProductOnAction(ActionEvent actionEvent) {
        if (!isRecordSearched) {
            new Alert(Alert.AlertType.WARNING, "Please search the record before attempting to update!").show();
            return;
        }

        // Confirmation Alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to update this record?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Update Confirmation");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isEmpty() || result.get() != ButtonType.YES) {
            return; // User clicked No or closed dialog
        }

        String productID = txtProductID.getText();
        String productName = txtProductName.getText();
        String productCategory = combProductCategory.getValue() != null ? combProductCategory.getValue().toString() : "";
        String stringProductUnitPrice = txtProductUnitPrice.getText();
        String stringProductTotalUnits = txtProductTotalUnits.getText();
        String supplierID=txtSupplierID.getText();



        if (productID.isEmpty() || productName.isEmpty() || productCategory.isEmpty() || stringProductUnitPrice.isEmpty() || stringProductTotalUnits.isEmpty() || supplierID.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }

        double productUnitPrice;
        int productTotalUnits;

        try {
            productUnitPrice = Double.parseDouble(stringProductUnitPrice);
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.WARNING, "Unit price must be a number!").show();
            return;
        }

        try {
            productTotalUnits = Integer.parseInt(stringProductTotalUnits);
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.WARNING, "Total units must be a number!").show();
            return;
        }


        Product updatedProduct = new Product(productID, productName, productCategory, productUnitPrice, productTotalUnits,productImgPath,supplierID);

        try {
            boolean isUpdated = productService.updateProduct(updatedProduct);

            if (isUpdated) {
                setupResponsiveGrid();
                new Alert(Alert.AlertType.INFORMATION, "Product Updated successfully!").show();
                loadProductTable();   // Optional: reload the table view
                clearProductFields(); // Optional: clear input fields
                initializeID();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update product.").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    private void clearProductFields() {
        txtProductID.clear();
        txtProductName.clear();
        combProductCategory.getSelectionModel().clearSelection();
        combProductCategory.setPromptText("Select category");
        txtProductUnitPrice.clear();
        txtProductTotalUnits.clear();
        productImageView.setImage(null);
        productImgPath = null;
        isRecordSearched = false;
        txtSupplierID.clear();
    }


    public void btnDeleteProductOnAction(ActionEvent actionEvent) {
        String deleteText = txtSearch.getText();

        if (deleteText.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter a value in the search box and search the record first!").show();
            return;
        }

        if (!isRecordSearched) {
            new Alert(Alert.AlertType.WARNING, "Please search the record before attempting to delete!").show();
            return;
        }

        // Confirmation Alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this record?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Delete Confirmation");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isEmpty() || result.get() != ButtonType.YES) {
            return; // User clicked No or closed dialog
        }

        try {
            boolean isDeleted = productService.deleteProductById(deleteText);

            if (isDeleted) {
                setupResponsiveGrid();
                System.out.println("Product deleted successfully.");
                new Alert(Alert.AlertType.INFORMATION, "Product deleted successfully!").show();
                loadProductTable();
                clearProductFields();
            } else {
                System.out.println("Product deletion failed.");
                new Alert(Alert.AlertType.WARNING, "Product not found or deletion failed.").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    public void btnClearProductOnAction(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Do you really want to clear all fields?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Confirm Clear");
        alert.setHeaderText("Clear User Form");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.YES) {
            clearProductFields();
        }
    }

    public void btnUploadImageProductOnAction(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Product Image");

        // Restrict file chooser to image files only
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );

        // Show open dialog
        File file = fileChooser.showOpenDialog(productImageView.getScene().getWindow());

        if (file != null) {
            Image image = new Image(file.toURI().toString());
            productImageView.setImage(image);

            productImgPath = file.getAbsolutePath();
        } else {
            new Alert(Alert.AlertType.INFORMATION, "No file selected.").show();
        }

    }

    private void loadProductCards(List<Product> products) {
        productGridPane.getChildren().clear();

        int column = 0;
        int row = 0;

        for (Product product : products) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/product_card.fxml"));
                AnchorPane card = loader.load();

                ProductCardController controller = loader.getController();
                controller.setCartUpdateListener(this);
                controller.setProductData(
                        product.getProductID(),
                        product.getProductName(),
                        product.getProductImgPath(),
                        product.getProductUnitPrice()
                );

                productGridPane.add(card, column++, row);
                GridPane.setMargin(card, new Insets(10));


                if (column == maxColumns) {
                    column = 0;
                    row++;
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void setupResponsiveGrid() {
        rootPane.widthProperty().addListener((obs, oldVal, newVal) -> {
            updateGridColumns(newVal.doubleValue());
        });
    }

    private void updateGridColumns(double width) {
        if (width < 800) {
            maxColumns = 3;
        } else {
            maxColumns = 5;
            productGridPane.setHgap(27); // adjust as needed
            productGridPane.setVgap(22); // adjust as needed
        }

        setGridColumns(maxColumns);
        loadProductCards(demoProducts);
    }


    private void setGridColumns(int count) {
        productGridPane.getColumnConstraints().clear();

        for (int i = 0; i < count; i++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setHgrow(Priority.ALWAYS);
            cc.setPercentWidth(100.0 / count); // evenly distribute columns
            productGridPane.getColumnConstraints().add(cc);
        }
    }




    public void loadCartTable() {
        // Validate cart items against DB stock
        for (CartProduct item : ProductCardController.cartItemList) {
            try {
                Product productById = productService.searchProductById(item.getProductID());

                if (productById!=null) {
                    int availableQty = productById.getProductTotalUnits();
                    String productName = productById.getProductName();

                    // Case 1: Cart qty > available stock → adjust
                    if (item.getProductQTY() > availableQty) {
                        item.setProductQTY(availableQty);

                        Alert alert = new Alert(Alert.AlertType.WARNING);
                        alert.setTitle("Stock Warning");
                        alert.setHeaderText("Insufficient Stock");
                        alert.setContentText("Product '" + productName +
                                "' only has " + availableQty + " units left.");
                        alert.showAndWait();
                    }

                    // Case 2: Stock < 2 → low stock alert
                    if (availableQty < 2) {
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Low Stock Alert");
                        alert.setHeaderText("Product Running Out!");
                        alert.setContentText("Product '" + productName +
                                "' is running low. Only " + availableQty + " unit(s) left.");
                        alert.showAndWait();
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        // Bind updated list to table
        tblCart.setItems(ProductCardController.cartItemList);

        colCartProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        colCartProductUnitPrice.setCellValueFactory(new PropertyValueFactory<>("productUnitPrice"));
        colCartProductQty.setCellValueFactory(new PropertyValueFactory<>("productQTY"));
        colCartProductPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
    }




    @Override
    public void onCartUpdated() {
        loadCartTable();
    }

    @Override
    public void onTotalUpdated(double total) {
        lblTotal.setText("Rs. " + String.format("%.2f", total));
    }



    public void btnRemoveCartOnAction(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to clear the cart?", ButtonType.YES, ButtonType.NO);
        alert.setHeaderText(null);
        alert.showAndWait();

        if (alert.getResult() == ButtonType.YES) {
            ProductCardController.getCartItemList().clear();
            tblCart.refresh();
            txtAmount.clear();
            lblTotal.setText("Rs. 0.00");
            lblBalance.setText("Rs. 0.00");

        }
    }

    public void btnOKOnAction(ActionEvent actionEvent) {
        try {
            String amountText = txtAmount.getText();

            if (amountText.isEmpty()) {
                new Alert(Alert.AlertType.INFORMATION, "Please enter the amount.").show();
                return;
            }

            double amountPaid = Double.parseDouble(amountText);
            double total = Double.parseDouble(lblTotal.getText().replace("Rs. ", ""));
            double balance = amountPaid - total;

            if (balance < 0) {
                lblBalance.setText("Insufficient amount!");
            } else {
                lblBalance.setText("Rs. " + String.format("%.2f", balance));
            }


            lblTotal1.setText("Total : Rs. " + String.format("%.2f", total));
            lblCash1.setText("Cash : Rs. " + String.format("%.2f", amountPaid));
            lblBallance1.setText("Balance : Rs. " + String.format("%.2f", balance));
            lblNoOfProducts1.setText("No of Products: " + ProductCardController.getCartItemList().size());

        } catch (NumberFormatException e) {
            lblBalance.setText("Invalid amount");
        }
    }


    public String generateNextSupplierID() {
        try {
            return supplierService.nextSupplierID();
        } catch (SQLException e) {
            e.printStackTrace();
            return "S001";
        }
    }


    public String initializeSupplierID() {
        return ("SupplierID : "+generateNextSupplierID());
    }


    public void btnAddOnAction(ActionEvent actionEvent) {
        String supplierID = lblSupplierID.getText().replace("SupplierID : ", "").trim();
        String supplierName=txtSupplierName.getText();
        String supplierCompany=txtSupplierCompany.getText();
        String supplierEmail=txtSupplierEmail.getText();
        String supplierPhoneNo=txtSupplierPhoneNo.getText();
        String supplierItemDicription=txtSupplierItems.getText();

        System.out.println(supplierID);
        System.out.println(supplierName);

        if (supplierName.isEmpty() || supplierCompany.isEmpty() || supplierEmail.isEmpty() || supplierPhoneNo.isEmpty() ||supplierItemDicription.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }

        if (!isValidEmail(supplierEmail)) {
            new Alert(Alert.AlertType.ERROR, "Invalid email format!").show();
            return;
        }

        if (!isValidPhoneNumber(supplierPhoneNo)) {
            new Alert(Alert.AlertType.ERROR, "Invalid phone number! Must be 10 digits and start with 0.").show();
            return;
        }

        try {
            boolean exists = supplierService.isSupplierExists(supplierName, supplierCompany, supplierEmail, supplierPhoneNo);

            if (exists) {
                new Alert(Alert.AlertType.WARNING, "Supplier already exists!").show();
                return;
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
            return;
        }


        Supplier newSupplier = new Supplier(supplierID, supplierName, supplierCompany, supplierEmail, supplierPhoneNo, supplierItemDicription);

        try {
            boolean isAdded = supplierService.addSupplier(newSupplier);

            if (isAdded) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier added successfully!").show();
                loadSupplierTable();   // Optional: reload the table view
                clearSupplierFields(); // Optional: clear input fields
                initializeSupplierID();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to add supplier.").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }


    }


    private void loadSupplierTable() {
        try {
            List<Supplier> allSupplierList = supplierService.getAllSupplier();

            tblSupplier.setItems(FXCollections.observableArrayList(allSupplierList));

            colSupplierID.setCellValueFactory(new PropertyValueFactory<>("supplierID"));
            colSupplierName.setCellValueFactory(new PropertyValueFactory<>("supplierName"));
            colSupplierCompany.setCellValueFactory(new PropertyValueFactory<>("supplierCompany"));
            colSupplierEmail.setCellValueFactory(new PropertyValueFactory<>("supplierEmail"));
            colSupplierPhoneNo.setCellValueFactory(new PropertyValueFactory<>("supplierPhoneNo"));
            colSupplierItemDetails.setCellValueFactory(new PropertyValueFactory<>("supplierItemDiscription")); // double-check spelling


        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load suppliers: " + e.getMessage()).show();
            e.printStackTrace();
        }

    }

    private void clearSupplierFields() {
        lblSupplierID.setText("");
        lblSupplierID.setText(initializeSupplierID());
        txtSupplierName.clear();
        txtSupplierCompany.clear();
        txtSupplierEmail.clear();
        txtSupplierPhoneNo.clear();
        txtSupplierItems.clear();
    }

    public void btnUpdateOnAction(ActionEvent actionEvent) {
        if (!isRecordSearched) {
            new Alert(Alert.AlertType.WARNING, "Please search the record before attempting to update!").show();
            return;
        }

        // Confirmation Alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to update this record?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Update Confirmation");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isEmpty() || result.get() != ButtonType.YES) {
            return; // User clicked No or closed dialog
        }

        String supplierID = lblSupplierID.getText().replace("SupplierID : ", "").trim();
        String supplierName=txtSupplierName.getText();
        String supplierCompany=txtSupplierCompany.getText();
        String supplierEmail=txtSupplierEmail.getText();
        String supplierPhoneNo=txtSupplierPhoneNo.getText();
        String supplierItemDicription=txtSupplierItems.getText();

        if (supplierName.isEmpty() || supplierCompany.isEmpty() || supplierEmail.isEmpty() || supplierPhoneNo.isEmpty() || supplierItemDicription.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }

        if (!isValidEmail(supplierEmail)) {
            new Alert(Alert.AlertType.ERROR, "Invalid email format!").show();
            return;
        }

        if (!isValidPhoneNumber(supplierPhoneNo)) {
            new Alert(Alert.AlertType.ERROR, "Invalid phone number! Must be 10 digits and start with 0.").show();
            return;
        }


        Supplier updatedSupplier = new Supplier(supplierID, supplierName, supplierCompany, supplierEmail, supplierPhoneNo, supplierItemDicription);

        try {
            boolean isUpdated = supplierService.updateSupplier(updatedSupplier);

            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Supplier Updated successfully!").show();
                loadSupplierTable();   // Optional: reload the table view
                clearSupplierFields(); // Optional: clear input fields
                initializeSupplierID();
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update supplier.").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    public void btnDeleteOnAction(ActionEvent actionEvent) {
        String deleteText = txtSearch.getText();

        if (deleteText.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter a value in the search box and search the record first!").show();
            return;
        }

        if (!isRecordSearched) {
            new Alert(Alert.AlertType.WARNING, "Please search the record before attempting to delete!").show();
            return;
        }

        // Confirmation Alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this record?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Delete Confirmation");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isEmpty() || result.get() != ButtonType.YES) {
            return; // User clicked No or closed dialog
        }

        try {
            boolean isDeleted = supplierService.deleteSupplierById(deleteText);

            if (isDeleted) {
                System.out.println("Supplier deleted successfully.");
                new Alert(Alert.AlertType.INFORMATION, "Supplier deleted successfully!").show();
                loadSupplierTable();
                clearSupplierFields();
            } else {
                System.out.println("Supplier deletion failed.");
                new Alert(Alert.AlertType.WARNING, "Supplier not found or deletion failed.").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    public void btnClearOnAction(ActionEvent actionEvent) {
        clearSupplierFields();
    }

    public String generateNextOrderID() {
        try {
            return orderService.nextOrderID();
        } catch (SQLException e) {
            e.printStackTrace();
            // fallback in case of error
            return "OD00001";
        }
    }

    public String initializeOrderID() {
        return ("Order ID : "+generateNextOrderID());
    }


    public void btnConfirmOrderOnAction(ActionEvent actionEvent) throws SQLException {

        String orderID = lblOrderID1.getText().replace("Order ID : ", "").trim();
        String orderDate= lblOrderDate1.getText().replace("Date : ", "").trim();
        String orderTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        Double orderTotal = Double.valueOf(lblTotal1.getText().replace("Total : Rs. ", "").trim());
        Double orderCash = Double.valueOf(lblCash1.getText().replace("Cash : Rs. ", "").trim());
        Double orderBalance = Double.valueOf(lblBallance1.getText().replace("Balance : Rs. ", "").trim());
        Integer orderNoOfProducts = Integer.valueOf(lblNoOfProducts1.getText().replace("No of Products: ", "").trim());
        String customerID = txtCustomerID1.getText();
        String customerEmail = txtCustomerEmail1.getText();

        if (customerID.isEmpty() || customerEmail.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }

        if (!isValidPhoneNumber(customerID)) {
            new Alert(Alert.AlertType.ERROR, "Invalid phone number! Must be 10 digits and start with 0.").show();
            return;
        }

        if (!isValidEmail(customerEmail) && !txtCustomerEmail1.getText().equalsIgnoreCase("NO")) {
            new Alert(Alert.AlertType.ERROR, "Please enter a valid email address (e.g., user@example.com) or type 'NO' if the customer has no email.").show();
            return;
        }

        // Build order details from the single source of truth
        ArrayList<OrderDetails> orderDetails = new ArrayList<>();
        ProductCardController.getCartItemList().forEach(cartItem -> {
            orderDetails.add(
                    new OrderDetails(
                            orderID,
                            cartItem.getProductID(),
                            cartItem.getProductName(),
                            cartItem.getProductQTY(),
                            cartItem.getProductUnitPrice(),
                            cartItem.getPrice()
                    )
            );
        });

        System.out.println(orderDetails);

        Order order = new Order(orderID, orderDate, orderTime, orderTotal, orderCash, orderBalance,
                orderNoOfProducts, customerID, customerEmail, orderDetails);

        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false); // Start transaction

            boolean isOrderAdded = orderService.addOrder(order);

            if (isOrderAdded) {
                boolean isOrderDetailAdded = addOrderDetails(orderDetails);
                boolean isStockUpdated = updateOrderDetails(orderDetails);

                if (isOrderDetailAdded && isStockUpdated) {
                    connection.commit();
                    new Alert(Alert.AlertType.INFORMATION,"Order Placed!").showAndWait();

                    // Always clear the same cart
                    ProductCardController.getCartItemList().clear();

                    // Generate bill
                    JasperDesign design = JRXmlLoader.load("src/main/resources/view/Report/Bill.jrxml");
                    JasperReport jasperReport = JasperCompileManager.compileReport(design);

                    Map<String, Object> parameters = new HashMap<>();
                    parameters.put("OrderID", order.getOrderId());

                    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, connection);
                    JasperExportManager.exportReportToPdfFile(jasperPrint, "bill.pdf");
                    JasperViewer.viewReport(jasperPrint, false);

                } else {
                    connection.rollback();
                    new Alert(Alert.AlertType.ERROR,"Failed to place order!").showAndWait();
                }
            } else {
                connection.rollback();
                new Alert(Alert.AlertType.ERROR,"Failed to place order!").showAndWait();
            }

        } catch (JRException |SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }finally {
            DBConnection.getInstance().getConnection().setAutoCommit(true);
        }
        clearConfirmOrderDetails();
        loadProductTable();
    }




    private Boolean addOrderDetails(List<OrderDetails> orderDetails) throws SQLException {
        for (OrderDetails details : orderDetails){
            Boolean isAdd = orderDetailsService.addOrderDetails(details);
            if(!isAdd){
                return false;
            }
        }
        return true;
    }



    private Boolean updateOrderDetails(List<OrderDetails> orderDetails) throws SQLException {
        for (OrderDetails details : orderDetails){
            Boolean isUpdate = orderDetailsService.updateOrderDetails(details);
            if(!isUpdate){
                return false;
            }
        }
        return true;
    }



    private void clearConfirmOrderDetails(){
        if (timeline!= null) {
            timeline.stop();
            timeline = null;
        }

        lblOrderID1.setText("Order ID : ");
        lblOrderDate1.setText("Date : ");
        lblOrderTime1.setText("Time : ");
        lblTotal1.setText("Total : ");
        lblCash1.setText("Cash : ");
        lblBallance1.setText("Balance : ");
        lblNoOfProducts1.setText("No of Products: ");
        txtCustomerID1.clear();
        txtCustomerEmail1.clear();

        ProductCardController.getCartItemList().clear();
        tblCart.refresh();
        tblConfirmOrder.refresh();
        txtAmount.clear();
        lblTotal.setText("Rs. 0.00");
        lblBalance.setText("Rs. 0.00");
    }


    Timeline timeline;

    private void loadOrderDateTime(){
        lblOrderID1.setText(initializeOrderID());
        java.util.Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        lblOrderDate1.setText("Date : " + simpleDateFormat.format(date));
//        lblTime.setText(String.valueOf(LocalDate.now()));

        timeline = new Timeline(
                new KeyFrame(Duration.ZERO, e->{
                    LocalTime now = LocalTime.now();
                    String formattedTime = String.format("Time : %02d : %02d : %02d",
                            now.getHour(), now.getMinute(), now.getSecond());
                    lblOrderTime1.setText(formattedTime);
                }),
                new KeyFrame(Duration.seconds(1))
        );
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();

    }

    public void btnPlaceOrderOnAction(ActionEvent actionEvent) {
        confirmOrderPain.setVisible(true);
        mainWindowPane.setVisible(false);
        loadOrderDateTime();
        loadConfirmOrderTable();
    }

    private void loadConfirmOrderTable(){
        tblConfirmOrder.setItems(ProductCardController.getCartItemList());

        colNo1.setCellValueFactory((TableColumn.CellDataFeatures<CartProduct, Number> cellData) ->
                new ReadOnlyObjectWrapper<>(tblConfirmOrder.getItems().indexOf(cellData.getValue()) + 1)
        );


        colProductID1.setCellValueFactory(new PropertyValueFactory<>("productID") );
        colProductName1.setCellValueFactory(new PropertyValueFactory<>("productName"));
        colUnitPrice1.setCellValueFactory(new PropertyValueFactory<>("productUnitPrice"));
        colQTY1.setCellValueFactory(new PropertyValueFactory<>("productQTY"));
        colSubTotal1.setCellValueFactory(new PropertyValueFactory<>("price"));
    }

    private boolean isStrongPassword(String password) {
        // At least 8 characters, one uppercase, one lowercase, one digit, one special character
        String pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        return password.matches(pattern);
    }

    String userRole;

    public void btnCreateAccountOnAction(ActionEvent actionEvent) {
        String userID = txtAccountID.getText();
        String userName = txtAccountName.getText();
        String userEmail = txtAccountUserName.getText();
        String userPassword = txtAccountPassword.getText();


        if (userID.isEmpty() || userName.isEmpty() || userEmail.isEmpty() || userPassword.isEmpty() || userRole.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }

        if (!isValidEmail(userEmail)) {
            new Alert(Alert.AlertType.ERROR, "Invalid email format!").show();
            return;
        }

        if (!isStrongPassword(userPassword)) {
            new Alert(Alert.AlertType.ERROR,
                    "Password must be at least 8 characters long and include a mix of uppercase, lowercase, numbers, and special characters (e.g., @, $, %, &).").show();
            return;
        }

        try {
            Boolean accountExcist = accountService.isAccountExcist(userID);
            if (accountExcist) {
                new Alert(Alert.AlertType.WARNING, "Account is already exists! ").show();
                return;
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
            return;
        }

        Account newAccount = new Account(userID, userName, userEmail, userPassword, userRole);

        try {
            boolean isAddedAccount = accountService.addAccount(newAccount);

            if (isAddedAccount) {
                new Alert(Alert.AlertType.INFORMATION, "Account added successfully!").show();
                loadAccountTable();   // Optional: reload the table view
                clearAccountFields(); // Optional: clear input fields
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to add customer.").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }

    }

    private void clearAccountFields() {
        txtAccountID.clear();
        txtAccountName.clear();
        txtAccountUserName.clear();
        txtAccountPassword.clear();
        roleToggleGroup.selectToggle(null);
    }

    private void loadAccountTable() {
        try {
            List<Account> allAccountDataList = accountService.getAllAccount();

            tblAccountData.setItems(FXCollections.observableArrayList(allAccountDataList));

            colAccountID.setCellValueFactory(new PropertyValueFactory<>("userID"));
            colAccountName.setCellValueFactory(new PropertyValueFactory<>("userName"));
            colAccountUserName.setCellValueFactory(new PropertyValueFactory<>("userEmail"));
            colAccountPassword.setCellValueFactory(new PropertyValueFactory<>("userPassword"));
            colAccountRole.setCellValueFactory(new PropertyValueFactory<>("userRole"));

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load users qwe: " + e.getMessage()).show();
            e.printStackTrace();
        }

    }

    public void btnUpdateAccountOnAction(ActionEvent actionEvent) {
        if (!isRecordSearched) {
            new Alert(Alert.AlertType.WARNING, "Please search the record before attempting to update!").show();
            return;
        }

        // Confirmation Alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to update this record?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Update Confirmation");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isEmpty() || result.get() != ButtonType.YES) {
            return; // User clicked No or closed dialog
        }

        String userID = txtAccountID.getText().trim();
        String userName = txtAccountName.getText().trim();
        String userEmail = txtAccountUserName.getText().trim();
        String userPassword = txtAccountPassword.getText().trim();


        if (userID.isEmpty() || userName.isEmpty() || userEmail.isEmpty() || userPassword .isEmpty() || userRole.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please fill all the fields!").show();
            return;
        }


        if (!isValidEmail(userEmail)) {
            new Alert(Alert.AlertType.ERROR, "Invalid email format!").show();
            return;
        }

        if (!isStrongPassword(userPassword)) {
            new Alert(Alert.AlertType.ERROR,
                    "Password must be at least 8 characters long and include a mix of uppercase, lowercase, numbers, and special characters (e.g., @, $, %, &).").show();
            return;
        }
        System.out.println(userRole);
        Account updatedAccount = new Account(userID, userName, userEmail, userPassword, userRole);
        System.out.println(updatedAccount);

        try {
            boolean isUpdated = accountService.updateAccount(updatedAccount);

            if (isUpdated) {
                new Alert(Alert.AlertType.INFORMATION, "Account Updated successfully!").show();
                loadAccountTable();   // Optional: reload the table view
                clearAccountFields(); // Optional: clear input fields
            } else {
                new Alert(Alert.AlertType.ERROR, "Failed to update account check ID again.").show();
            }
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    public void btnDeleteAccountOnAction(ActionEvent actionEvent) {
        String searchText = txtSearch.getText();

        if (searchText.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter a value in the search box and search the record first!").show();
            return;
        }

        if (!isRecordSearched) {
            new Alert(Alert.AlertType.WARNING, "Please search the record before attempting to delete!").show();
            return;
        }

        // Confirmation Alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this record?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Delete Confirmation");
        alert.setHeaderText(null);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isEmpty() || result.get() != ButtonType.YES) {
            return; // User clicked No or closed dialog
        }

        String deleteText = txtAccountID.getText();

        try {
            boolean isDeleted = accountService.deleteAccountById(deleteText);

            if (isDeleted) {
                System.out.println("Account deleted successfully.");
                new Alert(Alert.AlertType.INFORMATION, "Account deleted successfully!").show();
                loadAccountTable();
                clearAccountFields();
            } else {
                System.out.println("Account deletion failed.");
                new Alert(Alert.AlertType.WARNING, "Account not found or deletion failed.").show();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }


    public void btnOKAccountOnAction(ActionEvent actionEvent) {

        String userID = txtAccountID.getText();

        if (userID.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter a User ID.").show();
            return;
        }

        try {
            User user = userService.searchUserById(userID);

            if (user != null) {
                txtAccountName.setText(user.getUserName());
                txtAccountUserName.setText(user.getUserEmail()  );
            } else {
                // User doesn't exist
                new Alert(Alert.AlertType.ERROR, "User ID not found in user table.").show();
                txtAccountName.clear();
                txtAccountUserName.clear();
            }

        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage()).show();
        }
    }

    public void btnClearAccountOnAction(ActionEvent actionEvent) {
        clearAccountFields();
    }

    private void initializeRadio() {
        // Set up the toggle group
        roleToggleGroup = new ToggleGroup();
        radioAdmin.setToggleGroup(roleToggleGroup);
        radioUser.setToggleGroup(roleToggleGroup);

        // Ensure no radio button is selected by default
        roleToggleGroup.selectToggle(null);
    }

    public void getRoleOnAction(ActionEvent actionEvent) {
        if (radioAdmin.isSelected()){
            userRole="Admin";
        } else if (radioUser.isSelected()) {
            userRole="User";
        }else {
            userRole=null;
        }
    }

    public void setUserDetails(String id, String name, String role) {
        lblRole.setText(role);
        lblIDandName.setText(id + " - " + name);

        if (role.equalsIgnoreCase("User")){
            btnAccount.setVisible(false);
            btnSupplier.setVisible(false);
            btnEmployee.setVisible(false);
        }

    }

    public void loadDailySalesData() {
        lineChartDailySale.getData().clear();

        int currentYear = LocalDate.now().getYear();
        lineChartDailySale.setTitle("Daily Sales Overview - " + currentYear);
        lineChartDailySale.getXAxis().setLabel("Day of Month");
        lineChartDailySale.getYAxis().setLabel("Total Sales (Rs.)");
        lineChartDailySale.setLegendSide(Side.RIGHT);

        CategoryAxis xAxis = (CategoryAxis) lineChartDailySale.getXAxis();
        List<String> days = IntStream.rangeClosed(1, 31)
                .mapToObj(String::valueOf)
                .collect(Collectors.toList());
        xAxis.setCategories(FXCollections.observableArrayList(days));

        Map<String, XYChart.Series<String, Number>> seriesMap = new LinkedHashMap<>();

        try {
            List<DailySales> salesList = orderService.getDailySalesForYear(currentYear);

            for (DailySales dto : salesList) {
                String dayOfMonth = String.valueOf(dto.getDate().getDayOfMonth());
                String monthKey = dto.getDate().getYear() + "-" + String.format("%02d", dto.getDate().getMonthValue());

                XYChart.Series<String, Number> monthSeries =
                        seriesMap.computeIfAbsent(monthKey, k -> {
                            XYChart.Series<String, Number> series = new XYChart.Series<>();
                            series.setName("Sales - " + k);
                            return series;
                        });

                monthSeries.getData().add(new XYChart.Data<>(dayOfMonth, dto.getTotalSales()));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        lineChartDailySale.getData().addAll(seriesMap.values());
    }


    public void loadMonthlySalesToBarChart() {
        barChartDailySale.getData().clear();

        int currentYear = LocalDate.now().getYear();

        barChartDailySale.setTitle("Monthly Sales Overview - " + currentYear);
        barChartDailySale.getXAxis().setLabel("Month");
        barChartDailySale.getYAxis().setLabel("Total Sales (Rs.)");
        barChartDailySale.setLegendVisible(false);

        List<String> monthNames = Arrays.stream(Month.values())
                .map(m -> m.getDisplayName(TextStyle.FULL, Locale.ENGLISH))
                .collect(Collectors.toList());
        ((CategoryAxis) barChartDailySale.getXAxis())
                .setCategories(FXCollections.observableArrayList(monthNames));

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Monthly Sales");

        try {
            List<MonthlySales> salesList = orderService.getMonthlySalesForYear(currentYear);

            for (MonthlySales dto : salesList) {
                String monthName = Month.of(dto.getMonth())
                        .getDisplayName(TextStyle.FULL, Locale.ENGLISH);
                series.getData().add(new XYChart.Data<>(monthName, dto.getTotalSales()));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        barChartDailySale.getData().add(series);
    }


    public void loadProductCategoryPieChart() {
        pieChartProductCategory.getData().clear();

        try {
            List<ProductCategory> categoryData = productService.getProductCategoryTotals();
            Map<String, Integer> categoryTotals = new HashMap<>();
            int grandTotal = 0;

            for (ProductCategory dto : categoryData) {
                categoryTotals.put(dto.getCategory(),
                        categoryTotals.getOrDefault(dto.getCategory(), 0) + dto.getTotalUnits());
                grandTotal += dto.getTotalUnits();
            }

            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();
            for (Map.Entry<String, Integer> entry : categoryTotals.entrySet()) {
                String category = entry.getKey();
                int count = entry.getValue();
                double percentage = (count * 100.0) / grandTotal;
                String label = String.format("%s (%.1f%%)", category, percentage);
                pieChartData.add(new PieChart.Data(label, count));
            }

            pieChartProductCategory.setData(pieChartData);
            pieChartProductCategory.setTitle("Current Stock by Category");
            pieChartProductCategory.setLegendSide(Side.RIGHT);

            // Tooltips
            for (PieChart.Data data : pieChartData) {
                double percent = (data.getPieValue() * 100.0) / grandTotal;
                String tooltipText = String.format("%s: %d units (%.1f%%)",
                        data.getName(), (int) data.getPieValue(), percent);
                Tooltip.install(data.getNode(), new Tooltip(tooltipText));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load pie chart data.").show();
        }
    }


    public void loadUserGenderBarChart() {
        barChartUserGender.getData().clear();

        XYChart.Series<String, Number> genderSeries = new XYChart.Series<>();
        genderSeries.setName("Gender Distribution");

        try {
            List<GenderCount> genderData = userService.getUserCountByGender();

            for (GenderCount dto : genderData) {
                genderSeries.getData().add(new XYChart.Data<>(dto.getGender(), dto.getCount()));
            }

            barChartUserGender.getData().add(genderSeries);

            barChartUserGender.setTitle("User Count by Gender");
            barChartUserGender.getXAxis().setLabel("Gender");
            barChartUserGender.getYAxis().setLabel("Number of Users");

        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load gender distribution data.").show();
        }
    }


    public void loadDailyCustomerCountData() {
        lineChartDailyCustomer.getData().clear();
        lineChartDailyCustomer.setPrefWidth(800);

        int currentYear = LocalDate.now().getYear();
        lineChartDailyCustomer.setTitle("Daily Customer Count - " + currentYear);
        lineChartDailyCustomer.getXAxis().setLabel("Day of Month");
        lineChartDailyCustomer.getYAxis().setLabel("Number of Customers");
        lineChartDailyCustomer.setLegendSide(Side.RIGHT);

        // Configure X-axis
        CategoryAxis xAxis = (CategoryAxis) lineChartDailyCustomer.getXAxis();
        List<String> days = IntStream.rangeClosed(1, 31)
                .mapToObj(String::valueOf)
                .collect(Collectors.toList());
        xAxis.setCategories(FXCollections.observableArrayList(days));
        xAxis.setTickLabelRotation(0);
        xAxis.setAutoRanging(false);

        Map<String, XYChart.Series<String, Number>> seriesMap = new LinkedHashMap<>();

        try {
            List<DailyCustomerCount> dataList = orderService.getDailyCustomerCount(currentYear);

            for (DailyCustomerCount dto : dataList) {
                LocalDate date = dto.getDate();
                String dayOfMonth = String.valueOf(date.getDayOfMonth());
                String monthKey = date.getYear() + "-" + String.format("%02d", date.getMonthValue());

                XYChart.Series<String, Number> monthSeries = seriesMap.computeIfAbsent(monthKey, k -> {
                    XYChart.Series<String, Number> series = new XYChart.Series<>();
                    series.setName("\nCustomers - " + k);
                    return series;
                });

                monthSeries.getData().add(new XYChart.Data<>(dayOfMonth, dto.getCustomerCount()));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load daily customer data.").show();
        }

        lineChartDailyCustomer.getData().addAll(seriesMap.values());
    }



    public void btnCutomerDashboard(MouseEvent mouseEvent) {
        customerDashboardPane.setVisible(true);
        productDashboardPane.setVisible(false);
        orderDashboardPane.setVisible(false);
        employeeDashboardPane.setVisible(false);
    }

    public void btnCustomerReport(ActionEvent actionEvent) {
        try {
            JasperDesign design = JRXmlLoader.load("src/main/resources/view/Report/CustomerReport.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(design);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, DBConnection.getInstance().getConnection());
            JasperExportManager.exportReportToPdfFile(jasperPrint, "customer_report.pdf");
            JasperViewer.viewReport(jasperPrint, false);


        } catch (JRException | SQLException e) {
            throw new RuntimeException(e);

        }

    }

    public void btnProductDashboard(MouseEvent mouseEvent) {
        customerDashboardPane.setVisible(false);
        productDashboardPane.setVisible(true);
        orderDashboardPane.setVisible(false);
        employeeDashboardPane.setVisible(false);
    }

    public void btnProductReportOnAction(ActionEvent actionEvent) {
        try {
            JasperDesign design = JRXmlLoader.load("src/main/resources/view/Report/ProductReport.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(design);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, DBConnection.getInstance().getConnection());
            JasperExportManager.exportReportToPdfFile(jasperPrint, "product_report.pdf");
            JasperViewer.viewReport(jasperPrint, false);


        } catch (JRException | SQLException e) {
            throw new RuntimeException(e);

        }
    }


    public void btnOrderDashboard(MouseEvent mouseEvent) {
        customerDashboardPane.setVisible(false);
        productDashboardPane.setVisible(false);
        orderDashboardPane.setVisible(true);
        employeeDashboardPane.setVisible(false);
    }

    public void btnOrderReportOnAction(ActionEvent actionEvent) {
        try {
            JasperDesign design = JRXmlLoader.load("src/main/resources/view/Report/OrderReport.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(design);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, DBConnection.getInstance().getConnection());
            JasperExportManager.exportReportToPdfFile(jasperPrint, "order_report.pdf");
            JasperViewer.viewReport(jasperPrint, false);


        } catch (JRException | SQLException e) {
            throw new RuntimeException(e);

        }
    }

    public void btnEmployeeDashboard(MouseEvent mouseEvent) {
        customerDashboardPane.setVisible(false);
        productDashboardPane.setVisible(false);
        orderDashboardPane.setVisible(false);
        employeeDashboardPane.setVisible(true);
    }

    public void btnEmployeeReportOnAction(ActionEvent actionEvent) {
        try {
            JasperDesign design = JRXmlLoader.load("src/main/resources/view/Report/EmployeeReport.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(design);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, DBConnection.getInstance().getConnection());
            JasperExportManager.exportReportToPdfFile(jasperPrint, "employee_report.pdf");
            JasperViewer.viewReport(jasperPrint, false);


        } catch (JRException | SQLException e) {
            throw new RuntimeException(e);

        }
    }


    public void btnSlupplierReportOnAction(ActionEvent actionEvent) {
        try {
            JasperDesign design = JRXmlLoader.load("src/main/resources/view/Report/SupplierReport.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(design);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, DBConnection.getInstance().getConnection());
            JasperExportManager.exportReportToPdfFile(jasperPrint, "supplier_report.pdf");
            JasperViewer.viewReport(jasperPrint, false);


        } catch (JRException | SQLException e) {
            throw new RuntimeException(e);

        }
    }
}
