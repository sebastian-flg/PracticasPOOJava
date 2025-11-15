import javafx.application.Application;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SistemaEstudiantilS4564 extends Application 
{

    private ObservableList<EstudiantesSF> estudiantes;
    private TableView<EstudiantesSF> tabla;

    @Override
    public void start(Stage primaryStage) 
    {
        estudiantes = FXCollections.observableArrayList();

        tabla = new TableView<>(estudiantes);

        TableColumn<EstudiantesSF, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<EstudiantesSF, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<EstudiantesSF, Integer> colMatricula = new TableColumn<>("Matrícula");
        colMatricula.setCellValueFactory(new PropertyValueFactory<>("matricula"));

        TableColumn<EstudiantesSF, String> colSexo = new TableColumn<>("Sexo");
        colSexo.setCellValueFactory(new PropertyValueFactory<>("sexo"));

        tabla.getColumns().addAll(colNombre, colApellido, colMatricula, colSexo);

        Boton01Estilizado btnAgregar = new Boton01Estilizado("Agregar");
        Boton01Estilizado btnEditar = new Boton01Estilizado("Editar");
        Boton01Estilizado btnEliminar = new Boton01Estilizado("Eliminar");

        HBox panelBotones = new HBox(10, btnAgregar, btnEditar, btnEliminar);

        VBox root = new VBox(10, tabla, panelBotones);
        root.setPadding(new Insets(10));

        btnAgregar.setOnAction(e -> abrirDialogoAgregar());
        btnEditar.setOnAction(e -> abrirDialogoEditar());
        btnEliminar.setOnAction(e -> eliminarSeleccion());

        Scene scene = new Scene(root, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Sistema Estudiantil S4564");
        primaryStage.show();
    }

    private void abrirDialogoAgregar() 
    {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Agregar Estudiante");

        CampoFloresValidado txtNombre = new CampoFloresValidado();
        CampoFloresValidado txtApellido = new CampoFloresValidado();
        TextField txtMatricula = new TextField();

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.addRow(0, new Label("Nombre:"), txtNombre);
        grid.addRow(1, new Label("Apellido:"), txtApellido);
        grid.addRow(2, new Label("Matrícula:"), txtMatricula);

        RadioButton rbHombre = new RadioButton("Hombre");
        RadioButton rbMujer = new RadioButton("Mujer");
        ToggleGroup grupoSexo = new ToggleGroup();
        rbHombre.setToggleGroup(grupoSexo);
        rbMujer.setToggleGroup(grupoSexo);

        ImageView imgHombre = new ImageView(new Image(getClass().getResourceAsStream("/recursosFlores/hombre.jpg")));
        imgHombre.setFitWidth(80);
        imgHombre.setFitHeight(80);

        ImageView imgMujer = new ImageView(new Image(getClass().getResourceAsStream("/recursosFlores/mujer.jpg")));
        imgMujer.setFitWidth(80);
        imgMujer.setFitHeight(80);

        VBox vbHombre = new VBox(5, rbHombre, imgHombre);
        VBox vbMujer = new VBox(5, rbMujer, imgMujer);

        HBox hbSexo = new HBox(30, vbHombre, vbMujer); 

        grid.addRow(3, new Label("Sexo:"), hbSexo);

        Boton01Estilizado btnGuardar = new Boton01Estilizado("Guardar");
        grid.add(btnGuardar, 1, 4);

        btnGuardar.setOnAction(ev -> {
            String sexo = rbHombre.isSelected() ? "Hombre" : rbMujer.isSelected() ? "Mujer" : "";
            estudiantes.add(new EstudiantesSF(
                    txtNombre.getText(),
                    txtApellido.getText(),
                    Integer.parseInt(txtMatricula.getText()),
                    sexo
            ));
            dialog.close();
        });

        Scene scene = new Scene(grid, 400, 300); 
        dialog.setScene(scene);
        dialog.showAndWait();
    }


    private void abrirDialogoEditar() 
    {
        EstudiantesSF seleccionado = tabla.getSelectionModel().getSelectedItem();
        if(seleccionado != null) 
        {
            Stage dialog = new Stage();
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.setTitle("Editar Estudiante");

            CampoFloresValidado txtNombre = new CampoFloresValidado();
            CampoFloresValidado txtApellido = new CampoFloresValidado();
            TextField txtMatricula = new TextField();

            txtNombre.setText(seleccionado.getNombre());
            txtApellido.setText(seleccionado.getApellido());
            txtMatricula.setText(String.valueOf(seleccionado.getMatricula()));

            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.addRow(0, new Label("Nombre:"), txtNombre);
            grid.addRow(1, new Label("Apellido:"), txtApellido);
            grid.addRow(2, new Label("Matrícula:"), txtMatricula);

            Boton01Estilizado btnGuardar = new Boton01Estilizado("Guardar");
            grid.add(btnGuardar, 1, 3);

            btnGuardar.setOnAction(ev -> {
                seleccionado.setNombre(txtNombre.getText());
                seleccionado.setApellido(txtApellido.getText());
                seleccionado.setMatricula(Integer.parseInt(txtMatricula.getText()));
                tabla.refresh();
                dialog.close();
            });

            Scene scene = new Scene(grid, 300, 200);
            dialog.setScene(scene);
            dialog.showAndWait();
        }
    }

    private void eliminarSeleccion() 
    {
        EstudiantesSF seleccionado = tabla.getSelectionModel().getSelectedItem();
        if(seleccionado != null) {
            estudiantes.remove(seleccionado);
        }
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
