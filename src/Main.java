import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws FileNotFoundException, UnsupportedEncodingException {

        LSystem sierpinski = new LSystem();
        sierpinski.setName("Sierpinski Triangle");
        sierpinski.setAxiom("F-G-G");
        sierpinski.addRule('F', "F-G+F+G-F");
        sierpinski.addRule('G', "GG");
        sierpinski.setStepLength(6);
        sierpinski.setAngleIncrement(120);
        sierpinski.setIterations(4);
        sierpinski.setAllLetterForward(true);
        sierpinski.addSymbolColor("F", "green");
        sierpinski.addSymbolColor("G", "yellow");

        LSystem koch = new LSystem();
        koch.setName("Koch Curve");
        koch.setAxiom("F");
        koch.addRule('F', "F+F-F-F+F");
        koch.setStepLength(5);
        koch.setAngleIncrement(90);
        koch.setIterations(3);
        koch.addSymbolColor("F", "blue");

        LSystem kochSnowflake = new LSystem();
        kochSnowflake.setName("Koch's Snowflake");
        kochSnowflake.setAxiom("F++F++F");
        kochSnowflake.addRule('F', "F-F++F-F");
        kochSnowflake.setAngleIncrement(60);
        kochSnowflake.setStepLength(5);
        kochSnowflake.setIterations(4);
        kochSnowflake.setAllLetterForward(true);
        kochSnowflake.addSymbolColor("F", "blue");
        kochSnowflake.addSymbolColor("+", "black");
        kochSnowflake.addSymbolColor("-", "black");

        LSystem dragonCurve = new LSystem();
        dragonCurve.setName("Dragon Curve");
        dragonCurve.setAxiom("FX");
        dragonCurve.addRule('X', "X+YF+");
        dragonCurve.addRule('Y', "-FX-Y");
        dragonCurve.setAngleIncrement(90);
        dragonCurve.setStepLength(5);
        dragonCurve.setIterations(10);
        dragonCurve.setAllLetterForward(true);
        dragonCurve.addSymbolColor("F", "red");
        dragonCurve.addSymbolColor("X", "black");
        dragonCurve.addSymbolColor("Y", "black");
        dragonCurve.addSymbolColor("+", "black");
        dragonCurve.addSymbolColor("-", "black");


        LSystem tree = new LSystem();
        tree.setName("Fractal Tree");
        tree.setAxiom("F");
        tree.addRule('F', "FF-[-F+F+F]+[+F-F-F]");
        tree.setStepLength(5);
        tree.setAngleIncrement(25);
        tree.setIterations(4);
        tree.addSymbolColor("F", "green");
        tree.addSymbolColor("-", "brown");
        tree.addSymbolColor("+", "brown");


        String json = sierpinski.toJson();
        try (PrintStream out = new PrintStream("sierpinski-triangles.json", "UTF-8")) {
            out.print(json);
        }

        LSystem loadedLs;
        try (Scanner scanner = new Scanner(new File("sierpinski-triangles.json"), "UTF-8")) {
            StringBuilder sb = new StringBuilder();
            while (scanner.hasNextLine()) {
                sb.append(scanner.nextLine());
            }
            loadedLs = LSystem.fromJson(sb.toString());
        }

        JFrame frame = new JFrame(loadedLs.getName());
        frame.setContentPane(new DrawPanel(loadedLs));
        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setResizable(true);
        frame.setVisible(true);

        String expanded = loadedLs.rewrite();
        System.out.println("Rozwinięte słowo L-systemu: " + expanded);
    }
}
