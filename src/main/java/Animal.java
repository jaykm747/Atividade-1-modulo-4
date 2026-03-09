public class Animal {

    public String nome;
    public String som;

    public Animal(String nome, String som) {
        this.nome = nome;
        this.som = som;
    }
}
class Cachorro extends Animal {

    public Cachorro(String nome) {
        super(nome, "auau");
    }

    public void fazerSom() {
        System.out.println(nome + " som: " + som);
    }
}

class Gato extends Animal {

    public Gato(String nome) {
        super(nome, "miau miau");
    }

    public void fazerSom() {
        System.out.println(nome + " som: " + som);
    }
}

class Main {
    public static void main(String[] args) {

        Cachorro cachorro = new Cachorro("Cacau");
        Gato gato = new Gato("Pérola");

        cachorro.fazerSom();
        gato.fazerSom();

    }
}
