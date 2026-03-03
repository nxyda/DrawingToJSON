import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class LSystem {
    String name="unknown";
    String axiom = "";
    Map<Character,String> rules = new HashMap<>();
    double stepLength = 1.0;
    double angleIncrement = 90;
    int iterations = 1;
    boolean allLetterForward=true;
    private String backgroundImageUrl;

    public void addRule(char lhs, String rhs) {
        rules.put(lhs, rhs);
    }

    public void addRule(String lhs, String rhs) {
        if (lhs.length() != 1)
            throw new IllegalArgumentException("");
        rules.put(lhs.charAt(0), rhs);
    }

    public String rewrite(int iterations) {
        String current = axiom;

        for (int i = 0; i < iterations; i++) {
            StringBuilder next = new StringBuilder();

            for (char c : current.toCharArray()) {
                if (rules.containsKey(c)) {
                    next.append(rules.get(c));
                } else {
                    next.append(c);
                }
            }
            current = next.toString();
        }
        return current;
    }

    public String rewrite() {
        return rewrite(iterations);
    }

    String toJson() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson(this);
    }

    static LSystem fromJson(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, LSystem.class);
    }

    public String getAxiom() {
        return axiom;
    }

    public void setAxiom(String axiom) {
        this.axiom = axiom;
    }

    public void setIterations(int iterations) {
        this.iterations = iterations;
    }

    public void setStepLength(double stepLength) {
        this.stepLength = stepLength;
    }

    public void setAngleIncrement(double angleIncrement) {
        this.angleIncrement = angleIncrement;
    }

    public double getStepLength() {
        return stepLength;
    }

    public double getAngleIncrement() {
        return angleIncrement;
    }


    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public boolean isAllLetterForward() {
        return allLetterForward;
    }

    public void setAllLetterForward(boolean allLetterForward) {
        this.allLetterForward = allLetterForward;
    }


    Map<String,String> symbolColors = new HashMap<>();

    public void addSymbolColor(String symbol, String colorName) {
        symbolColors.put(symbol, colorName);
    }

    public Color getColorForSymbol(char c) {
        String name = symbolColors.getOrDefault(String.valueOf(c), "black");
        return switch(name.toLowerCase()) {
            case "red" -> Color.RED;
            case "green" -> Color.GREEN;
            case "blue" -> Color.BLUE;
            case "yellow" -> Color.YELLOW;
            case "orange" -> Color.ORANGE;
            case "magenta" -> Color.MAGENTA;
            case "cyan" -> Color.CYAN;
            case "brown" -> new Color(139, 69, 19);
            default -> Color.BLACK;
        };
    }

    public void setBackgroundImageUrl(String url) {
        this.backgroundImageUrl = url;
    }

    public String getBackgroundImageUrl() {
        return backgroundImageUrl;
    }
}
