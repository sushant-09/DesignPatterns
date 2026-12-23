package structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Drawing implements Shape{

    private final List<Shape> shapes = new ArrayList<>();

    public void addShape(Shape shape){
        if(shape == this){
            throw new IllegalArgumentException("a drawing cannot contain itself"); //prevent infinite recursion -> stack overflow error
        }
        if(shape != null) {
            shapes.add(shape);
        }
    }

    public void removeShape(Shape shape){
        shapes.remove(shape);
    }

    @Override
    public void draw() {
        for(Shape shape: shapes){
            shape.draw();
        }
    }
}
