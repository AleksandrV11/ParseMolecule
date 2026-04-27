package org.example;

import java.util.*;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ParseMolecule {

    public static Map<String, Integer> getAtoms(String formula) {
        validateBrackets(formula);
        validateElements(formula);
        Parser parser = new Parser(formula);
        return parser.parseFormula(formula);
    }

    private static void validateElements(String formula) {
        for (int i = 0; i < formula.length(); i++) {
            char element = formula.charAt(i);

            if (Character.isUpperCase(element)) {
                if (i + 1 < formula.length() &&
                        Character.isLowerCase(formula.charAt(i + 1))) {
                    i++;
                }

            } else if (Character.isDigit(element)) {
                continue;

            } else if (element == '(' || element == ')' ||
                    element == '{' || element == '}' ||
                    element == '[' || element == ']') {
                continue;

            } else {
                throw new IllegalArgumentException("Wrong formula");
            }
        }
    }

    private static void validateBrackets(String formula) {
        Stack<Character> characterStack = new Stack<>();

        for (char c : formula.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                characterStack.push(c);
            }
            if (c == ')' || c == '}' || c == ']') {
                if (characterStack.isEmpty()) {
                    throw new IllegalArgumentException("Wrong formula");
                }
                char start = characterStack.pop();
                if (c == ')' && start != '(') {
                    throw new IllegalArgumentException("Wrong formula");
                }
                if (c == ']' && start != '[') {
                    throw new IllegalArgumentException("Wrong formula");
                }
                if (c == '}' && start != '{') {
                    throw new IllegalArgumentException("Wrong formula");
                }
            }
        }

        if (!characterStack.isEmpty()) {
            throw new IllegalArgumentException("Wrong formula");
        }
    }

}
