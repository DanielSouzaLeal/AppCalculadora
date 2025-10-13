import javax.swing.SwingUtilities;

public class AppCalcSwing {
    public static void main(String[] args) throws Exception {

        SwingUtilities.invokeLater(() -> {
            
        CalcForm fCalc = new CalcForm(); //Instancia o OBJETO
        fCalc.setVisible(true); //Torna o OBJETO Visível

        });
    }
}
