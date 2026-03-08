package forelesning.uke11.arv.geometry;

public class Square extends Rectangle {

    public Square(double side) {
        super(side, side);
    }

    public void setX(double newX) {
        this.x = newX;
        this.y = newX;
    }

    public void setSide(double side){
        this.x = side;
        this.y = side;
    }

    public static void main(String[] args) {
        Square sq = new Square(12);
        sq.setX(14);

        System.out.println(sq.getX() +""+ sq.getY());

        Rectangle s = new Square(10);
        s.setX(15);
        System.out.println(s.getY());
    }
}
