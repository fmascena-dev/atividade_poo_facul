public class Carro extends Automovel {

    int tetoSolar; // 0 - não, 1 - sim
    int aberto; // 0 - não, 1 - sim

    public void abrirFechar(){
        if (tetoSolar == 1) {
            if (aberto == 0){
                aberto = 1;
                System.out.println("Teto aberto!");
            } else {
                aberto = 0;
                System.out.println("Teto fechado!");
            }
        } else {
            System.out.println("Este carro não possui teto solar!");
        }
    }
}