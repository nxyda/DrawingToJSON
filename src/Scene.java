import java.awt.Color;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Scene {

    List<Line2D> lines = new ArrayList<>();
    List<Color> colors = new ArrayList<>();

    void addLine(double x1, double y1, double x2, double y2) {
        lines.add(new Line2D.Double(x1, y1, x2, y2));
        colors.add(Color.BLACK);
    }

    Rectangle2D getBounds() {
        if (lines.isEmpty()) {
            return new Rectangle2D.Double(0, 0, 1, 1);
        }

        Rectangle2D bounds = lines.get(0).getBounds2D();

        for (int i = 1; i < lines.size(); i++) {
            bounds = bounds.createUnion(lines.get(i).getBounds2D());
        }
        return bounds;
    }

    void render(String commands, double step, double angleIncrement, boolean allLetterForward, LSystem ls) {
        double x = 0, y = 0;
        double angle = 0;
        Stack<double[]> stack = new Stack<>();
        lines.clear();
        colors.clear();

        for (char c : commands.toCharArray()) {
            switch(c) {
                case 'F':
                case 'G':
                    if (c == 'F' || allLetterForward) {
                        double newX = x + step * Math.cos(angle);
                        double newY = y + step * Math.sin(angle);
                        lines.add(new Line2D.Double(x, y, newX, newY));
                        colors.add(ls.getColorForSymbol(c));
                        x = newX;
                        y = newY;
                    }
                    break;
                case '+':
                    angle += Math.toRadians(angleIncrement);
                    break;
                case '-':
                    angle -= Math.toRadians(angleIncrement);
                    break;
                case '[':
                    stack.push(new double[]{x, y, angle});
                    break;
                case ']':
                    if (!stack.isEmpty()) {
                        double[] state = stack.pop();
                        x = state[0];
                        y = state[1];
                        angle = state[2];
                    }
                    break;
            }
        }
    }

}
