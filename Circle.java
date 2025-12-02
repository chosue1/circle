package UNIT5;


    public class Circle {
        private int x, y;
        private double radius;

        //default constructor
        public Circle() {
            x = 0;
            y = 0;
            radius = 1;
        }
        //general purpose constructor
        public Circle(int a, int b, double r) {
            x = a;
            y = b;
            radius = r;
        }

        public double getArea() {
            return Math.PI * radius * radius;
        }

        public boolean isInCircle(int m, int n) {
            return Math.sqrt(Math.pow(m - x, 2) + Math.pow(n - y,2)) < radius;
        }

        public void translation(int dx,int dy) {
            x += dx;
            y += dy;
        }

        public void scale(double factor) {
            radius *= factor;
        }

        public int getX() { return x;}
        public void setX(int x) { this.x = x;}
        public int getY() { return y;}
        public void setY(int y) { this.y = y;}
        public double getRadius() { return radius;}
        public void setRadius(double radius) { this.radius = radius; }

        public void translate(int i, int i1) {
        }
    }



