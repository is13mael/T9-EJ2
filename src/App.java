public class App {
    public static void main(String[] args) throws Exception {
        Animales goofy = new Perro("goofy");
        Animales milu = new Perro("milu");
        Animales snoopy = new  Perro("snoopy");
        Animales pluto = new Perro("pluto");
        Animales ayudante_de_santa_claus = new Perro("ayudante_de_santa_claus");
        Animales laika = new Perro("laika");

        Animales rocinante = new Caballo("rocinante");
        Animales bucefalo = new Caballo("bucefalo");
        Animales pegaso = new Caballo("pegaso");

        Animales garfield = new Gato("garfield");
        Animales tom = new Gato("tom");
        Animales silvestre = new Gato("silvestre");

        Animales paula = new Persona("paula");
        Animales javier = new Persona("javier");
        Animales pato_lucas = new Persona("pato_lucas");

        System.out.println(goofy);
        System.out.println(milu);
        System.out.println(snoopy);
        System.out.println(pluto);
        System.out.println(ayudante_de_santa_claus);
        System.out.println(laika);

        System.out.println(rocinante);
        System.out.println(bucefalo);
        System.out.println(pegaso);

        System.out.println(garfield);
        System.out.println(tom);
        System.out.println(silvestre);

        System.out.println(paula);
        System.out.println(javier);
        System.out.println(pato_lucas);
    }
}
