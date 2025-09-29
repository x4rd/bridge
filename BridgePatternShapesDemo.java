public class BridgePatternShapesDemo {
    public static void main(String[] args) {
        Shape redCircle = new Circle(new RedColor());
        Shape blueSquare = new Square(new BlueColor());
        Shape blueCircle = new Circle(new BlueColor());

        redCircle.draw();
        blueSquare.draw();
        blueCircle.draw();
    }
}
