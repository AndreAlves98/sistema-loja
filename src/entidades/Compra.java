package entidades;

public class Compra {
    // Características (Atributos)
    private String nomeCliente, cpf;
    private double valorBruto;

    // Construtor: Prepara a compra assim que ela nasce
    public Compra(String nomeCliente, String cpf, double valorBruto) {
        this.nomeCliente = nomeCliente;
        this.cpf = cpf;
        this.valorBruto = valorBruto;
    }

    public Compra(String nome, double valor) {
    }

    //Comportamentos (Métodos)

    public double calcularDesconto() {
        return this.valorBruto * 0.10; // 10% de desconto
    }

    public double calcularImposto() {
        return this.valorBruto * 0.135; // 13.5% de imposto
    }

    public double calcularValorFinal(){
        return this.valorBruto - calcularDesconto() + calcularImposto();
    }



    // Regra do Crédito (Parcelamento em 3X com Juros)
    public double calcularJurosTotais() {
        double valorFinal = calcularValorFinal();
        return valorFinal * 0.015 * 3; // 1.5% por meses
    }

    public double calcularTotalComJuros() {
        return calcularValorFinal() + calcularJurosTotais();
    }

    //Getters para mostrar os dados no Main
    public String getNomeCliente() { return nomeCliente; }
    public String getCpf() { return cpf; }
    public double getValorBruto() {return  valorBruto; }
}
