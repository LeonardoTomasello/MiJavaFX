
package controllers;


import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;


public class AppController implements Initializable {
    @FXML
    private Label lblRespuesta;
    
    @FXML
    private TextField txtNumero;
    
    @FXML
    private TextField txtDni;
    
    @FXML
    private Label lblMsj;
    
    @FXML
    private RadioButton rb1;
    
    @FXML
    private RadioButton rb2;
    
    @FXML
    private ToggleGroup tgSexo;
    
    //Acá vamos a cargar lo correspondiente a TABLEVIEW. Para funcionar, creamos la clase persona con getters y setters
    @FXML
    private TableView<Persona> tabla;
    @FXML
    private TableColumn<Persona, String> colNombre;
    @FXML
    private TableColumn<Persona, Number> colDni;
    @FXML
    private TableColumn<Persona, String> colSexo;
    
    Persona p = null;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        lblMsj.setVisible(false);
        //Acá debajo colocamos la vinculación de las columnas buildeadas con el nombre de cada atributo(DEBEN tener getter)
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colDni.setCellValueFactory(new PropertyValueFactory<>("dni"));
        colSexo.setCellValueFactory(new PropertyValueFactory<>("sexo"));
    }    
    
    @FXML
    public void aceptar(){
        this.lblRespuesta.setText("Hola mundo");
    }
    
    @FXML
    public void guardar(ActionEvent event) {
        System.out.println(txtNumero.getText());
        System.out.println(txtDni.getText());
        
        //Vamos a crear un objeto del tipo Persona y se lo agregamos a la tabla 
        String sexo = ((RadioButton) tgSexo.getSelectedToggle()).getText();
        p = new Persona(txtNumero.getText(), txtDni.getText(), sexo);
        tabla.getItems().add(p);
        
        System.out.println(rb1.isSelected());
        System.out.println(rb2.isSelected());
        lblMsj.setVisible(true);
        lblMsj.setText("Persona guardada! ");       
    }
    
    //método básico para modificar algún objeto de la tabla
    @FXML
    public void actualizarDni(ActionEvent event) { 
        p.setDni("88888888");
        this.tabla.refresh();
    }
    
    //método básico para eliminar algún objeto de la tabla. Luego asignar a un botón
    @FXML
    public void eliminarPersona (ActionEvent event) { 
        Persona pSeleccionada = this.tabla.getSelectionModel().getSelectedItem(); //Recuperamos la persona seleccionada
        this.tabla.getItems().remove(pSeleccionada);
    }
    
    //método básico para mostrar todos los datos de la tabla. Luego asignar a un botón
    @FXML
    public void mostrarDatos (ActionEvent event) { 
        for (Persona p: tabla.getItems()) {
            System.out.println(p);
        }
    }
    
    //método básico para cargar una lista dentro de nuestra tabla. Luego asignar a un botón
    @FXML
    public void setearOtraLista (ActionEvent event) { 
        List<Persona> pers = new ArrayList<>();
        String sexo = "Femenino";
        pers.add(new Persona("p1", "123", sexo));
        pers.add(new Persona("p2", "1234", sexo));
        pers.add(new Persona("p3", "12345", sexo));
        pers.add(new Persona("p4", "123456", sexo));
        
        this.tabla.getItems().setAll(pers);
    }
    
    
}
