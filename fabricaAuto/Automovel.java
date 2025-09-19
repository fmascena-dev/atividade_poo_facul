public class Automovel {

    String modelo;
    String cor;
    String placa;
    int ligado; // 0- não 1 - sim
    int movimento; // 0 - não 1 - sim

    public void ligar() {
        ligado = 1;
        System.out.println(modelo + " está ligado!");
    }

    public void mover() {
        if (movimento == 0) {
            movimento = 1;
            System.out.println(modelo + " está em movimento!");
        } else {
            System.out.println(modelo + " já está em movimento!");
        }
    }

    public void parar() {
        if (movimento == 1) {
            movimento = 0;
            System.out.println(modelo + " está parado!");
        } else {
            System.out.println(modelo + " já está parado.");
        }
    }
}
