package com.benediktas.demojavafxproject.controllers;

import com.benediktas.demojavafxproject.Application;
import com.benediktas.demojavafxproject.util.AlertUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class MainController {
    @FXML
    private StackPane contentArea;

    private Parent homeView;
    private Parent gameView;
    private Parent userView;

    @FXML
    public void initialize() throws  IOException{
        showHome();
    }

    @FXML
    public void showHome() throws IOException{
        if(homeView == null){
            homeView = FXMLLoader.load(Application.class.getResource("home.fxml"));
        }
        showView(homeView);
        //AlertUtil.show(AlertUtil.Status.CONFIRMATION, "Are you ready ?","Some error");
    }

    @FXML
    public void showGames() throws IOException{
        if(gameView == null){
            gameView = FXMLLoader.load(Application.class.getResource("game.fxml"));
        }
        showView(gameView);
    }

    @FXML
    public void showUsers() throws IOException{
        if(userView == null){
            userView = FXMLLoader.load(Application.class.getResource("users.fxml"));
        }

        showView(userView);
    }




    private void showView(Parent view){
        if(view instanceof Region region){
            region.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
        }
        contentArea.getChildren().setAll(view);
    }
}
