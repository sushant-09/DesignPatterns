package structural.composite;

public class Main {
    public static void main(String[] args) {

        Drawing innerDrawing = new Drawing();
        innerDrawing.addShape(new Circle());
        innerDrawing.addShape(new Square());

        Drawing outerDrawing = new Drawing();
        outerDrawing.addShape(new Square());
        outerDrawing.addShape(innerDrawing);

        Shape root = outerDrawing;
        root.draw();
    }
}