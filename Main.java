public class Main {
    static String lightColor(int k) {
        if (k % 3 == 0) {
            return "red";
        } else if (k % 3 == 1) {
            return "orange";
        } else {
            return "gold";
        }
    }

    static void rect(Turtle t, double w, double h) {
        t.down();
        for (int i = 0; i < 2; i++) {
            t.forward(h);
            t.right(90);
            t.forward(w);
            t.right(90);
        }
        t.up();
    }

    static void bowLoop(Turtle t, boolean leftSide) {
        t.down();
        if (leftSide) {
            t.left(45);
            for (int i = 0; i < 4; i++) {
                t.forward(15);
                t.left(90);
            }
            t.right(45);
        } else {
            t.right(45);
            for (int i = 0; i < 4; i++) {
                t.forward(15);
                t.right(90);
            }
            t.left(45);
        }
        t.up();
    }

    static void light(Turtle t, String color) {
        double gap = 2.0;
        double step = 1.5;

        t.up();
        t.right(90);
        t.forward(gap);
        t.left(90);

        t.penColor(color);
        t.down();
        for (int i = 0; i < 12; i++) {
            t.forward(step);
            t.right(30);
        }
        t.up();

        t.right(90);
        t.backward(gap);
        t.left(90);

        t.penColor("green");
        t.down();
    }

    static void sideWithLights(Turtle t, double s, int n, boolean mirror) {
        double seg = s / (n + 1);
        for (int k = 0; k < n; k++) {
            t.forward(seg);
            int idx = mirror ? (n - 1 - k) : k;
            light(t, lightColor(idx));
        }
        t.forward(seg);
    }

    static void tier(Turtle t, double w, double cut, boolean top, int n) {
        double s = top ? w : cut * 2.0 / Math.sqrt(3);
        double chord = w - 2.0 * cut / Math.sqrt(3);

        t.penColor("green");
        t.down();
        t.right(30);
        sideWithLights(t, s, n, false);

        if (top) {
            t.right(120);
        } else {
            t.up();
            t.right(60);
            t.forward(chord);
            t.right(60);
            t.down();
        }
        sideWithLights(t, s, n, true);
        t.right(120);
        t.forward(w);
        t.right(90);
        t.up();
    }

    public static void main(String[] args) {
        Turtle christmasTurtle = new Turtle();

        christmasTurtle.left(90);
        christmasTurtle.up();

        christmasTurtle.left(90);
        christmasTurtle.forward(160);
        christmasTurtle.right(90);

        christmasTurtle.right(90);
        christmasTurtle.forward(48);
        christmasTurtle.right(90);
        christmasTurtle.penColor("brown");
        christmasTurtle.down();
        christmasTurtle.forward(24);
        christmasTurtle.left(90);
        christmasTurtle.forward(24);
        christmasTurtle.left(90);
        christmasTurtle.forward(24);
        christmasTurtle.up();
        christmasTurtle.left(90);
        christmasTurtle.forward(72);
        christmasTurtle.right(90);

        int tiers = 3;
        double bottomWidth = 120.0;
        double shrink = 30.0;
        double step = 45.0;
        int lightsPerSide = 3;

        for (int i = 0; i < tiers; i++) {
            double w = bottomWidth - i * shrink;
            boolean top = (i == tiers - 1);

            tier(christmasTurtle, w, step, top, lightsPerSide);

            if (!top) {
                christmasTurtle.forward(step);
                christmasTurtle.right(90);
                christmasTurtle.forward(shrink / 2.0);
                christmasTurtle.left(90);
            }
        }

        christmasTurtle.backward(step * (tiers - 1));
        christmasTurtle.left(90);
        christmasTurtle.forward(shrink / 2.0 * (tiers - 1));
        christmasTurtle.right(90);

        double boxSize = 70.0;

        christmasTurtle.right(90);
        christmasTurtle.forward(190);
        christmasTurtle.left(90);
        christmasTurtle.backward(24);

        christmasTurtle.penColor("red");
        rect(christmasTurtle, boxSize, boxSize);

        christmasTurtle.forward(boxSize);
        christmasTurtle.left(90);
        christmasTurtle.forward(5);
        christmasTurtle.right(90);

        christmasTurtle.down();
        christmasTurtle.forward(12);
        christmasTurtle.right(90);
        christmasTurtle.forward(boxSize + 10);
        christmasTurtle.right(90);
        christmasTurtle.forward(12);
        christmasTurtle.right(90);
        christmasTurtle.forward(5);
        christmasTurtle.up();
        christmasTurtle.forward(boxSize);
        christmasTurtle.down();
        christmasTurtle.forward(5);
        christmasTurtle.up();
        christmasTurtle.right(90);

        christmasTurtle.backward(boxSize);
        christmasTurtle.right(90);
        christmasTurtle.forward(5 + boxSize / 2.0);
        christmasTurtle.left(90);

        christmasTurtle.down();
        christmasTurtle.penColor("orange");
        christmasTurtle.forward(boxSize + 12);
        christmasTurtle.up();

        christmasTurtle.backward(boxSize / 2.0 + 12);
        christmasTurtle.left(90);
        christmasTurtle.forward(boxSize / 2.0);
        christmasTurtle.right(90);
        christmasTurtle.right(90);
        christmasTurtle.down();
        christmasTurtle.penColor("gold");
        christmasTurtle.forward(boxSize);
        christmasTurtle.up();

        christmasTurtle.backward(boxSize / 2.0);
        christmasTurtle.left(90);
        christmasTurtle.forward(boxSize / 2.0 + 12);

        christmasTurtle.penColor("orange");
        bowLoop(christmasTurtle, true);
        bowLoop(christmasTurtle, false);
        christmasTurtle.forward(100);
    }
}