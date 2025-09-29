public class FactoryPattern {
    public static void main(String[] args) {
        // Creating an instance of the factory
        ShapeFactory shapeFactory = new ShapeFactory();

        // Using the factory to create different shapes
        Shape circle = shapeFactory.getShape("CIRCLE");
        circle.draw();

        Shape square = shapeFactory.getShape("SQUARE");
        square.draw();

        Shape rectangle = shapeFactory.getShape("RECTANGLE");
        rectangle.draw();
    }
    
}
