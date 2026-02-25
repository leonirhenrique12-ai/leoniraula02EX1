public class Carro {
    //Atributos
    private String cor;
    private String modelo;
    private int ano;

    //Construtor
    public Carro(String cor, String modelo,  int ano){
        this.cor = cor;
        this.modelo = modelo;
        this.ano =ano;
    }
    //Metodos
    public void acelerar() {
        System.out.println(modelo + "\nestá acelerando!");
    }
    
    public void frear(){
        System.out.println(modelo + "\nestá freando!");
    }
}