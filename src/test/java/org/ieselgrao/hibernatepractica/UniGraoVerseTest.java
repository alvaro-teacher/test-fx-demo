package org.ieselgrao.hibernatepractica;
import javafx.geometry.VerticalDirection;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;
import org.junit.jupiter.api.*;
import org.testfx.api.FxToolkit;
import org.testfx.framework.junit5.ApplicationTest;

//import org.testfx.matcher.control.TableViewMatchers;
//import static org.hamcrest.CoreMatchers.hasItem;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.testfx.api.FxAssert.verifyThat;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UniGraoVerseTest extends ApplicationTest {

    // Randomizar nombres para evitar repeticiones con tests repetidos
    // Two random chars
    static final String randomSuffix = " " + (char)('A' + (int)(Math.random() * 26)) + (char)('A' + (int)(Math.random() * 26));
    String solarSystemName = "ss testeo" + randomSuffix;
    // String solarSystemUpdateName = "ss actualizado" + randomSuffix;
    String planetName = "P testeo" + randomSuffix;
    String planetName2 = "P testeo bis" + randomSuffix;
    String updatePlanetName = "P actualizado" + randomSuffix;
    // String updatePlanetName2 = "P actualizado bis" + randomSuffix;

    @Override
    public void start(Stage stage) throws Exception {
        new UniGraoVerse().start(stage);
    }

    @AfterEach
    public void tearDown() throws Exception {
        // Esto cierra la ventana, limpia los hilos de JavaFX y
        // prepara el terreno para que el siguiente @Test llame a start() de nuevo.
        FxToolkit.hideStage();
        FxToolkit.cleanupStages();
    }

    @Test
    @Order(1)
    public void testCrearSolarSystem()
    {
        clickOn("Init (SQLite)");
        clickOn("#addButton");
        var textFields = lookup(".text-field").queryAllAs(TextField.class);
        var fieldsArray = textFields.toArray(new TextField[0]);

        clickOn(fieldsArray[0]).write(solarSystemName);
        clickOn(fieldsArray[1]).write("Estrella Testeo");
        clickOn(fieldsArray[2]).write("555");
        clickOn(fieldsArray[3]).write("10");
        clickOn("Save");

        TableView<List<String>> table = lookup("#mainTableView").queryAs(TableView.class);
        boolean existe = table.getItems().stream()
                .anyMatch(fila -> fila.contains(solarSystemName));
        assertTrue(existe, "El sistema " + solarSystemName + " no esta en la tabla tras crearse");
    }

    @Test
    @Order(2)
    public void testSolarSystemPersiste()
    {

        clickOn("Init (SQLite)");
        TableView<List<String>> table = lookup("#mainTableView").queryAs(TableView.class);
        List<List<String>> contenidoTabla = table.getItems();
        boolean existe = table.getItems().stream()
                .anyMatch(fila -> fila.contains(solarSystemName));
        assertTrue(existe, "El sistema " + solarSystemName + " no esta en la tabla tras reiniciar app.");
    }



    @Test
    @Order(3)
    public void testAddPlanets() {

        // Crear planeta en el primera sistema solar, sea el que sea

        clickOn("Init (SQLite)");
        doubleClickOn(".table-row-cell");

        // Add Planet 1
        clickOn("#addButton");
        var textFields = lookup(".text-field").queryAllAs(TextField.class);
        var fieldsArray = textFields.toArray(new TextField[0]);
        clickOn(fieldsArray[0]).write(planetName);
        clickOn(fieldsArray[1]).write("1e24");
        clickOn(fieldsArray[2]).write("3000");
        clickOn(fieldsArray[3]).write("9.8");
        clickOn(fieldsArray[4]).write("2024-01-01");
        clickOn("Save");

        // Add Planet 2
        clickOn("#addButton");
        var fieldsP2 = lookup(".text-field").queryAllAs(TextField.class).toArray(new TextField[0]);
        clickOn(fieldsP2[0]).write(planetName2);
        clickOn(fieldsP2[1]).write("2e24");
        clickOn(fieldsP2[2]).write("4000");
        clickOn(fieldsP2[3]).write("12.5");
        clickOn(fieldsP2[4]).write("2024-02-02");
        clickOn("Save");

        TableView<List<String>> table = lookup("#mainTableView").queryAs(TableView.class);
        boolean p1 = table.getItems().stream().anyMatch(f -> f.contains(planetName));
        boolean p2 = table.getItems().stream().anyMatch(f -> f.contains(planetName2));
        assertTrue(p1 && p2);
    }

    @Test
    @Order(4)
    public void testPlanetsPersiste() {
        clickOn("Init (SQLite)");
        doubleClickOn(".table-row-cell", MouseButton.PRIMARY);
        TableView<List<String>> table = lookup("#mainTableView").queryAs(TableView.class);
        boolean p1 = table.getItems().stream().anyMatch(f -> f.contains(planetName));
        boolean p2 = table.getItems().stream().anyMatch(f -> f.contains(planetName2));
        assertTrue(p1 && p2);
    }

    @Test
    @Order(5)
    public void testUpdatePlanets() {
        clickOn("Init (SQLite)");
        doubleClickOn(".table-row-cell", MouseButton.PRIMARY);

        scroll(10, VerticalDirection.DOWN); // Force scroll to render all cells


        // Update ONLY P1
        doubleClickOn(planetName);
        press(KeyCode.CONTROL, KeyCode.A).release(KeyCode.A, KeyCode.CONTROL).eraseText(1).write(updatePlanetName).push(KeyCode.ENTER);
    }

    @Test
    @Order(6)
    public void testUpdatePlanetsPersiste() {
        clickOn("Init (SQLite)");
        doubleClickOn(".table-row-cell");
        scroll(10, VerticalDirection.DOWN); // Force scroll to render all cells

        TableView<List<String>> table = lookup("#mainTableView").queryAs(TableView.class);
        boolean p1 = table.getItems().stream().anyMatch(f -> f.contains(updatePlanetName));
        assertTrue(p1);
    }

    @Test
    @Order(7)
    public void testDeletePlanets() {
        // delete ONLY PLANET 2
        clickOn("Init (SQLite)");
        doubleClickOn(".table-row-cell");
        scroll(10, VerticalDirection.DOWN); // Force scroll to render all cells
        clickOn(planetName2);
        clickOn("#deleteButton");
    }

    @Test
    @Order(8)
    public void testDeletePlanetsPersiste() {
        clickOn("Init (SQLite)");
        doubleClickOn(".table-row-cell");
        TableView<List<String>> table = lookup("#mainTableView").queryAs(TableView.class);
        boolean p2Gone = table.getItems().stream().noneMatch(f -> f.contains(planetName2));
        assertTrue(p2Gone);
    }

//    @Test
//    @Order(9)
//    public void testUpdateSolarSystem() {
//        clickOn("Init (SQLite)");
//        doubleClickOn(solarSystemName);
//        press(KeyCode.CONTROL, KeyCode.A).release(KeyCode.A, KeyCode.CONTROL).eraseText(1).write(solarSystemUpdateName).push(KeyCode.ENTER);
//    }

//    @Test
//    @Order(10)
//    public void testUpdateSolarSystemPersiste() {
//        clickOn("Init (SQLite)");
//        TableView<List<String>> table = lookup("#mainTableView").queryAs(TableView.class);
//        boolean up = table.getItems().stream().anyMatch(f -> f.contains(solarSystemUpdateName));
//        assertTrue(up);
//    }

    @Test
    @Order(11)
    public void testDeleteSolarSystem() {
        clickOn("Init (SQLite)");
        scroll(10, VerticalDirection.DOWN); // Force scroll to render all cells
        clickOn(solarSystemName);
        clickOn("#deleteButton");
    }

    @Test
    @Order(12)
    public void testDeleteSolarSystemPersiste() {
        clickOn("Init (SQLite)");
        scroll(10, VerticalDirection.DOWN); // Force scroll to render all cells
        TableView<List<String>> table = lookup("#mainTableView").queryAs(TableView.class);
        boolean gone = table.getItems().stream().noneMatch(f -> f.contains(solarSystemName));
        assertTrue(gone);
    }


}
