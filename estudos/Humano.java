package estudos;

public class Humano extends SerVivo{

    public Humano() {
        super(42);
    }

    @Override
    public void respirar() {
        System.out.println(this.idade);
        System.out.println("inalando e exalando co2");
    }
}
