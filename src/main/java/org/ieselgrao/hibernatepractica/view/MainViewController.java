package org.ieselgrao.hibernatepractica.view;

import javafx.fxml.FXML;
import org.ieselgrao.hibernatepractica.UniGraoVerse;
import org.ieselgrao.hibernatepractica.dao.PersistenceService;

import java.io.IOException;

public class MainViewController {

    /**
     * It goes to the "play" scene with MySQL Steup
     */
    @FXML
    public void newLoginMySQL()
    {
        try {
            PersistenceService.selectPersistenceUnit("unidad-mysql");
            UniGraoVerse.main.goScene("play");
        }
        catch(IOException e) {
            System.exit(1);
        }
    }

    @FXML
    public void newLoginSQLite()
    {
        try {
            PersistenceService.selectPersistenceUnit("unidad-sqlite");
            UniGraoVerse.main.goScene("play");
        }
        catch(IOException e) {
            System.exit(1);
        }
    }

    /**
     * It goes to the "credits" scene.
     */
    @FXML
    public void readCredits()
    {
        try{
            UniGraoVerse.main.goScene("credits");
        }catch(IOException e){
            System.exit(1);
        }
    }

}
