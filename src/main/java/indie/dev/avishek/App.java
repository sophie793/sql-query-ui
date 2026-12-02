package indie.dev.avishek;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App extends JFrame {
    protected Dimension theDimension;
    
    public App() {
        super("SQL Query UI");
        this.setDimension(new Dimension(300, 200));
        
        this.setSize(this.getDimension());
        this.setDefaultCloseOperation(App.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App());
    }

    protected Dimension getDimension() {
        return this.theDimension;
    }

    protected App setDimension(Dimension aDimension) {
        this.theDimension = aDimension;
        return this;
    }
}