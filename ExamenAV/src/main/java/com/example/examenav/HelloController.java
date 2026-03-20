package com.example.examenav;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.shape.*;

public class HelloController {

    @FXML
    protected Circle circulo;

    @FXML
    protected void mostrar() {

        circulo.setVisible(true);
    }
    @FXML
    protected Rectangle rectangle;

    @FXML
     protected void esenanar (){
        rectangle.setVisible(true);
        circulo.setVisible(false);

    }



}
