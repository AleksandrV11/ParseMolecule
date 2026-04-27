package org.example;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {

    private List<List<Integer>> listIndex = new ArrayList<>();

    public Parser(String formula) {
        findingIndices(formula);
    }

    public Map<String, Integer> parseFormula(String formula) {
        return compute(getNodes(), formula);
    }

    private void findingIndices(String formula) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < formula.length(); i++) {
            char c = formula.charAt(i);
            if (c == '(') {
                stack.push(i);
            }
            if (c == ')') {
                int start = stack.pop();
                listIndex.add(List.of(start, i));
            }
        }

        for (int i = 0; i < formula.length(); i++) {
            char c = formula.charAt(i);
            if (c == '[') {
                stack.push(i);
            }
            if (c == ']') {
                int start = stack.pop();
                listIndex.add(List.of(start, i));
            }
        }

        for (int i = 0; i < formula.length(); i++) {
            char c = formula.charAt(i);
            if (c == '{') {
                stack.push(i);
            }
            if (c == '}') {
                int start = stack.pop();
                listIndex.add(List.of(start, i));
            }
        }
    }

    private void parseAtoms(String resultSubstring, int current, Map<String, Integer> result) {
        Pattern pattern = Pattern.compile("([A-Z][a-z]*)(\\d*)");
        Matcher matcher = pattern.matcher(resultSubstring);

        while (matcher.find()) {
            String name = matcher.group(1);
            String count = matcher.group(2);

            int multiplier = count.isEmpty()
                    ? current
                    : Integer.parseInt(count) * current;

            result.put(name, result.getOrDefault(name, 0) + multiplier);
        }
    }

    private List<Node> getNodes() {
        List<Node> nodes = new ArrayList<>();

        for (List<Integer> list : listIndex) {
            nodes.add(new Node(list.get(0), list.get(1)));
        }

        List<Node> roots = new ArrayList<>();

        for (Node first : nodes) {
            Node temp = null;

            for (Node second : nodes) {
                if (first == second) {
                    continue;
                }

                if (second.getStart() < first.getStart() && second.getFinish() > first.getFinish()) {

                    if (temp == null || (second.getFinish() - second.getStart()) < (temp.getFinish() - temp.getStart())) {
                        temp = second;
                    }
                }
            }

            if (temp != null) {
                temp.getChildren().add(first);
            } else {
                roots.add(first);
            }
        }

        return roots;
    }

    private Map<String, Integer> compute(List<Node> roots, String formula) {
        Map<String, Integer> result = new HashMap<>();

        Node root = new Node(0, formula.length() - 1);
        root.getChildren().addAll(roots);

        dfs(root, formula, result);

        return result;
    }

    private void dfs(Node node, String formula, Map<String, Integer> result) {
        int current = node.getMultiplier() * getMultiplier(node, formula);
        String part = formula.substring(node.getStart(), node.getFinish() + 1);

        for (Node child : node.getChildren()) {
            int end = child.getFinish() + 1;

            while (end < formula.length() && Character.isDigit(formula.charAt(end))) {
                end++;
            }

            String childPart = formula.substring(child.getStart(), end);
            part = part.replace(childPart, "");
        }

        parseAtoms(part, current, result);

        for (Node child : node.getChildren()) {
            child.setMultiplier(current);
            dfs(child, formula, result);
        }
    }

    private int getMultiplier(Node node, String formula) {
        String nameLast = formula.substring(node.getFinish() + 1);

        Pattern pattern = Pattern.compile("^(\\d+)");
        Matcher matcher = pattern.matcher(nameLast);

        return matcher.find() ? Integer.parseInt(matcher.group(1)) : 1;
    }


}
