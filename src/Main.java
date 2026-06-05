public class Main {

    public static void main(String[] args) {

        Figura triangulo = new Triangulo(6, 4, 5, 5, 6);
        Figura rectangulo = new Rectangulo(8, 5);
        Figura circulo = new Circulo(3);

        System.out.println("Triángulo");
        System.out.println("Área: " + triangulo.calcularArea());
        System.out.println("Perímetro: " + triangulo.calcularPerimetro());

        System.out.println("\nRectángulo");
        System.out.println("Área: " + rectangulo.calcularArea());
        System.out.println("Perímetro: " + rectangulo.calcularPerimetro());

        System.out.println("\nCírculo");
        System.out.println("Área: " + circulo.calcularArea());
        System.out.println("Perímetro: " + circulo.calcularPerimetro());
    }
}