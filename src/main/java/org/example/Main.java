package org.example;

public class Main {
    public static void main(String[] args) {
        //  K4[O(СO3)N(SO3)2]2

        String molecule = "{((H)2)[O]}";
        System.out.println(" " + molecule);                                            // Логування
        System.out.println(" Відповідь :  " + ParseMolecule.getAtoms(molecule));        // Логування

        //   K4[ON(SO3)2]2
       // "{((H)2)[O]}"
    }
}