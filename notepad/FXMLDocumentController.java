/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML2.java to edit this template
 */
package notepad;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;

/**
 *
 * @author CYB3R_W0LF
 */
public class FXMLDocumentController implements Initializable {

    @FXML
    private TextArea display;
    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void openOnAction(ActionEvent event) throws FileNotFoundException {
        
        FileChooser fileChooser = new FileChooser();
        File file = fileChooser.showOpenDialog(null);
        String s="";
        Scanner sc = new Scanner(file);
        while(sc.hasNext())
        {
        s+=sc.nextLine()+"\n";
        
        
        }
        display.setText(s);
        
    }

    @FXML
    private void saveOnAction(ActionEvent event) throws IOException {
    
    FileChooser fileChooser = new FileChooser();
    File file = fileChooser.showSaveDialog(null);
    
    String str;
    str=display.getText();
    FileWriter fw= new FileWriter(file,true);
    fw.write(str);
    fw.close();
    
    
    
    
    
    }

    @FXML
    private void newOnAction(ActionEvent event) {
    }
    
}
