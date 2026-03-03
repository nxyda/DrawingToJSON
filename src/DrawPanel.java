import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

public class DrawPanel extends JPanel {
    Scene scene = new Scene();
    LSystem ls;

    public DrawPanel(LSystem ls) {
        this.ls = ls;
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        if (scene.lines.isEmpty()) {
            String commands = ls.rewrite();
            scene.render(commands, ls.getStepLength(), ls.getAngleIncrement(), ls.isAllLetterForward(), ls);
        }

        Rectangle2D bounds = scene.getBounds();
        int margin = 20;

        double scaleX = (getHeight() - margin) / bounds.getWidth();
        double scaleY = (getWidth() - margin) / bounds.getHeight();
        double scale = Math.min(scaleX, scaleY);

        g2.translate(getWidth() / 2.0, getHeight() / 2.0);
        g2.rotate(-Math.PI / 2);
        g2.scale(scale, -scale);
        g2.translate(-bounds.getCenterX(), -bounds.getCenterY());

        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i < scene.lines.size(); i++) {
            g2.setColor(scene.colors.get(i));
            g2.draw(scene.lines.get(i));
        }
    }
}

