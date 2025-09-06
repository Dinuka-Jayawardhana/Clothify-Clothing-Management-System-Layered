package controller;

import Interfaces.CartUpdateListener;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import dto.CartProduct;

import java.net.URL;
import java.util.ResourceBundle;

public class ProductCardController implements Initializable {
    public ImageView imgProduct;
    public Label lblProductName;
    public Label lblProductPrice;
    public Spinner spinnerQTY;
    public Label lblProductID;
    private CartUpdateListener cartUpdateListener; // This is your listener

    SpinnerValueFactory<Integer> valueFactory=new SpinnerValueFactory.IntegerSpinnerValueFactory(1,100);
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        valueFactory.setValue(1);
        spinnerQTY.setValueFactory(valueFactory);
    }

    public void setProductData(String productID,String name, String imagePath, double price) {
        lblProductID.setText(productID);
        lblProductName.setText(name);
        lblProductPrice.setText("Rs. " + String.format("%.2f", price));

        if (imagePath != null && !imagePath.isEmpty()) {
            Image image = new Image("file:" + imagePath);
            imgProduct.setImage(image);
        } else {
            imgProduct.setImage(null);
        }
    }

    public static final ObservableList<CartProduct> cartItemList = FXCollections.observableArrayList();

    double total=0.0;

    public void btnAddToCartOnAction(ActionEvent actionEvent) {
        String productID = lblProductID.getText();
        String productName = lblProductName.getText();
        double unitPrice = Double.parseDouble(lblProductPrice.getText().replace("Rs. ", ""));
        int quantity = (int) spinnerQTY.getValue();

        boolean itemUpdated = false;

        // Loop through the cart list and update if item already exists
        for (int i = 0; i < cartItemList.size(); i++) {
            CartProduct item = cartItemList.get(i);
            if (item.getProductID().equals(productID) && item.getProductName().equals(productName)) {
                int newQty = item.getProductQTY() + quantity;
                double newPrice = unitPrice * newQty;
                CartProduct updatedItem = new CartProduct(productID, productName, unitPrice, newQty, newPrice);
                cartItemList.set(i, updatedItem); // Force refresh in TableView
                itemUpdated = true;
                break;
            }
        }

        // If item not found, add as new item
        if (!itemUpdated) {
            double price = unitPrice * quantity;
            CartProduct newItem = new CartProduct(productID, productName, unitPrice, quantity, price);
            cartItemList.add(newItem);
        }

        double total = 0;

        for (CartProduct item : cartItemList) {
            System.out.println(item);
            total += item.getPrice(); // assuming getPrice() = unitPrice * quantity
        }

        System.out.println("Total: Rs. " + total);


        // Reset quantity spinner
        valueFactory.setValue(1);


        // Notify the cart table to update
        if (cartUpdateListener != null) {
            cartUpdateListener.onCartUpdated();
            cartUpdateListener.onTotalUpdated(total);
        }
    }

    // Method to set the listener from outside
    public void setCartUpdateListener(CartUpdateListener listener) {
        this.cartUpdateListener = listener;
    }

    public static ObservableList<CartProduct> getCartItemList() {
        return cartItemList;
    }
}