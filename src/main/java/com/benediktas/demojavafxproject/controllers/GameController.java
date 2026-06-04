package com.benediktas.demojavafxproject.controllers;

import com.benediktas.demojavafxproject.database.GameDAO;
import com.benediktas.demojavafxproject.models.Game;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class GameController {
    @FXML
    public TextField title;
    @FXML
    public TextField platform;
    @FXML
    public ChoiceBox<String>  type;
    @FXML
    public TextArea description;

    @FXML
    public Button registerBtn;

    @FXML
    public TableView<Game> gameList;
    @FXML
    public TableColumn<Game, String> idColumn;
    @FXML
    public TableColumn<Game, String> titleColumn;
    @FXML
    public TableColumn<Game, String> platformColumn;
    @FXML
    public TableColumn<Game, String> typeColumn;
    @FXML
    public TableColumn<Game, String> descriptionColumn;

    private final ObservableList<Game> games = FXCollections.observableArrayList();
    private final GameDAO gameDAO = new GameDAO();


    public void save(){

    }
}
