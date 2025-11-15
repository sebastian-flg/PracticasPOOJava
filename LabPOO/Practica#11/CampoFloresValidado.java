import javafx.scene.control.TextField;

public class CampoFloresValidado extends TextField 
{
    public CampoFloresValidado() 
    {
        this.textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.matches("[a-zA-Z\\s]*")) {
                setText(oldText);
            }
        });
    }
}


