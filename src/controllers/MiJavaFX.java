package controllers;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MiJavaFX extends Application {

    @Override
    public void start(Stage stage) throws Exception{
//        Label titulo = new Label("hola mundo");
//        
//        TextField txtNombre = new TextField();
//        
//        
//        RadioButton rbNivel = new RadioButton("Primario");
//        RadioButton rbNivel2 = new RadioButton("Secundario");
//        ToggleGroup tgGrupo = new ToggleGroup();
//        
//        rbNivel.setToggleGroup(tgGrupo);
//        rbNivel2.setToggleGroup(tgGrupo);
//        
//        ComboBox<String> cmbPaises = new ComboBox<>();
//        cmbPaises.getItems().addAll("Argentina","Brasil","Chile", "Uruguay");
//        cmbPaises.setPromptText("Seleccione un pais");
//        
//        CheckBox chkSuscripcion = new CheckBox("Desea recibir notificaciones?");
//        
//        Button enviar = new Button("Enviar");
//        
//        Label lblResultado = new Label();
//        
//        //VBox layout = new VBox(10,titulo, txtNombre, rbNivel, rbNivel2, cmbPaises, chkSuscripcion, enviar, lblResultado);
//        
//        //HBox layout = new HBox(10, titulo, txtNombre, rbNivel, rbNivel2, cmbPaises);
//        
//        //layout.setAlignmnent(Pos.CENTER);
//        
//        Scene scene = new Scene(layout,300,200);
//        
//        stage.setScene(scene);
//        stage.show();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/view.fxml"));
               
        Scene scene = new Scene(loader.load());
        
        stage.setScene(scene);
        
        stage.show();

    }
    
    
    public static void main(String[] args) {
        
        Application.launch();
        
        
    }


    
}
