public class Moto extends Veiculo{
    private String dogKiller;
    public Moto(String marca, String modelo, int ano, String dogKiller){
        super(marca, modelo, ano);
        this.dogKiller = dogKiller;
    }

    @Override
    public void exibirDados(){
        super.exibirDados();
        System.out.println("DogKiller: "+ this.dogKiller);
    }

    public String getDogKiller() {
        return dogKiller;
    }

    public void setDogKiller(String dogKiller) {
        this.dogKiller = dogKiller;
    }
}
