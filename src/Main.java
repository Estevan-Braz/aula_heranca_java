public class Main {
    public static void main(String[] args) {
        Veiculo teste[] = new Veiculo[5];
        teste[0] = new Veiculo("prim" , "prim" , 2018);
        teste[1] = new Carro("Renault" , "Captur" , 2018, 4);
        teste[2] = new Moto("BMW" , "V01" , 2018, "Aluminio");
        for (int i=0; i<3; i++){
            teste[i].exibirDados();
            System.out.println("--------------");
        }

    }
}