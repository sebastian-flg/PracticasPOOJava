import javafx.scene.control.Button;

public class Boton01Estilizado extends Button 
{
    public Boton01Estilizado(String texto) 
    {
        super(texto);
        setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold;");
    }

}