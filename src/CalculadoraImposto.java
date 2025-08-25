public class CalculadoraImposto {
    private Imposto imposto;

    public void setImposto(Imposto imposto) {
        this.imposto = imposto;
    }

    public double calcularImposto(double valor){
        if (imposto == null){
            throw new IllegalStateException("Imposto inválido!");
        }
        return imposto.calcularImposto(valor);
    }
}
