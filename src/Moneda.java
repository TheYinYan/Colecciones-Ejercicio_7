public class Moneda {
    private String[] valores = { "1 céntimo", "2 céntimos", "5 céntimos", "10 céntimos", "25 céntimos", "50 céntimos",
            "1 euro", " 2 euros" };
    private String[] posiciones = { "cara", "cruz" };

    String valor;
    String posicion;

    public Moneda() {
        posicion = posiciones[(int) (Math.random() * 2)];
        valor = valores[(int) (Math.random() * 8)];
    }

    @Override
    public String toString() {
        return String.format("%s - %s", valor, posicion);
    }

    public void setValores(String[] valores) {
        this.valores = valores;
    }

    public String getValor() {
        return valor;
    }

    public String getPosicion() {
        return posicion;
    }
}
