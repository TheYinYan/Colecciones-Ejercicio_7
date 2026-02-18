import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Moneda> listaMoneda = new ArrayList<Moneda>(6);
        Moneda newMoneda = new Moneda();
        listaMoneda.add(newMoneda);

        for (int i = 0; i < 5; i++) {
            String ultimoValor = newMoneda.getValor();
            String ultimaPosicion = newMoneda.getPosicion();

            do {
                newMoneda = new Moneda();
            } while (!newMoneda.getPosicion().equals(ultimaPosicion) && !newMoneda.getValor().equals(ultimoValor));
            listaMoneda.add(newMoneda);
        }
        for (Moneda moneda : listaMoneda) {
            System.out.println(moneda);
        }
    }

}