package com.example.calculatrice;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // ===== ÉTAPE 1 : Déclarer les variables =====
    // Ces variables mémorisent l'état de la calculatrice

    private TextView tvExpression;   // Affiche "12 + 5"
    private TextView tvResultat;     // Affiche "17"

    private double premierNombre = 0;    // Le premier nombre (ex: 12)
    private double deuxiemeNombre = 0;   // Le deuxième nombre (ex: 5)
    private String operateur = "";       // L'opération choisie (+, -, *, /)
    private String affichageActuel = ""; // Ce qu'on voit à l'écran
    private boolean nouveauNombre = false; // Est-ce qu'on commence un nouveau nombre ?

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===== ÉTAPE 2 : Connecter les variables aux boutons de l'écran =====
        tvExpression = findViewById(R.id.tvExpression);
        tvResultat   = findViewById(R.id.tvResultat);

        // Connecter chaque bouton
        Button btn0            = findViewById(R.id.btn0);
        Button btn1            = findViewById(R.id.btn1);
        Button btn2            = findViewById(R.id.btn2);
        Button btn3            = findViewById(R.id.btn3);
        Button btn4            = findViewById(R.id.btn4);
        Button btn5            = findViewById(R.id.btn5);
        Button btn6            = findViewById(R.id.btn6);
        Button btn7            = findViewById(R.id.btn7);
        Button btn8            = findViewById(R.id.btn8);
        Button btn9            = findViewById(R.id.btn9);
        Button btnVirgule      = findViewById(R.id.btnVirgule);
        Button btnAddition     = findViewById(R.id.btnAddition);
        Button btnSoustraction = findViewById(R.id.btnSoustraction);
        Button btnMultiplication = findViewById(R.id.btnMultiplication);
        Button btnDivision     = findViewById(R.id.btnDivision);
        Button btnEgal         = findViewById(R.id.btnEgal);
        Button btnAC           = findViewById(R.id.btnAC);
        Button btnSigne        = findViewById(R.id.btnSigne);
        Button btnPourcent     = findViewById(R.id.btnPourcent);

        // ===== ÉTAPE 3 : Définir ce qui se passe quand on clique =====

        // -- Boutons chiffres (0 à 9) --
        View.OnClickListener ecouteurChiffre = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button boutonClique = (Button) v;
                String chiffre = boutonClique.getText().toString();

                // Si on commence un nouveau nombre, on remet l'affichage à zéro
                if (nouveauNombre) {
                    affichageActuel = "";
                    nouveauNombre = false;
                }

                // On ajoute le chiffre à ce qui est déjà affiché
                affichageActuel += chiffre;
                tvResultat.setText(affichageActuel);
            }
        };

        // Appliquer l'écouteur à tous les boutons chiffres
        btn0.setOnClickListener(ecouteurChiffre);
        btn1.setOnClickListener(ecouteurChiffre);
        btn2.setOnClickListener(ecouteurChiffre);
        btn3.setOnClickListener(ecouteurChiffre);
        btn4.setOnClickListener(ecouteurChiffre);
        btn5.setOnClickListener(ecouteurChiffre);
        btn6.setOnClickListener(ecouteurChiffre);
        btn7.setOnClickListener(ecouteurChiffre);
        btn8.setOnClickListener(ecouteurChiffre);
        btn9.setOnClickListener(ecouteurChiffre);

        // -- Bouton virgule (.) --
        btnVirgule.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // On ajoute un point seulement s'il n'y en a pas déjà un
                if (!affichageActuel.contains(".")) {
                    if (affichageActuel.isEmpty()) {
                        affichageActuel = "0";
                    }
                    affichageActuel += ".";
                    tvResultat.setText(affichageActuel);
                }
            }
        });

        // -- Boutons opérateurs (+, -, ×, ÷) --
        View.OnClickListener ecouteurOperateur = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button boutonClique = (Button) v;

                // Si l'affichage n'est pas vide, on mémorise le premier nombre
                if (!affichageActuel.isEmpty()) {
                    premierNombre = Double.parseDouble(affichageActuel);
                }

                // On mémorise quel opérateur a été choisi
                String symbole = boutonClique.getText().toString();
                if (symbole.equals("×")) operateur = "*";
                else if (symbole.equals("÷")) operateur = "/";
                else if (symbole.equals("−")) operateur = "-";
                else operateur = "+";

                // On affiche l'expression en cours (ex: "12 +")
                tvExpression.setText(formaterNombre(premierNombre) + " " + symbole);
                nouveauNombre = true; // Le prochain chiffre commence un nouveau nombre
            }
        };

        btnAddition.setOnClickListener(ecouteurOperateur);
        btnSoustraction.setOnClickListener(ecouteurOperateur);
        btnMultiplication.setOnClickListener(ecouteurOperateur);
        btnDivision.setOnClickListener(ecouteurOperateur);

        // -- Bouton = (calculer le résultat) --
        btnEgal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!affichageActuel.isEmpty() && !operateur.isEmpty()) {
                    deuxiemeNombre = Double.parseDouble(affichageActuel);

                    // Récupérer le symbole pour l'expression
                    String symboleAffichage = operateur
                            .replace("*", "×").replace("/", "÷").replace("-", "−");

                    // Afficher l'expression complète (ex: "12 + 5 =")
                    tvExpression.setText(
                            formaterNombre(premierNombre) + " " +
                                    symboleAffichage + " " +
                                    formaterNombre(deuxiemeNombre) + " ="
                    );

                    // Faire le calcul
                    double resultat = calculer(premierNombre, deuxiemeNombre, operateur);

                    // Afficher le résultat
                    tvResultat.setText(formaterNombre(resultat));
                    affichageActuel = formaterNombre(resultat);
                    operateur = "";
                    nouveauNombre = true;
                }
            }
        });

        // -- Bouton AC (tout effacer) --
        btnAC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Réinitialiser toutes les variables
                affichageActuel = "";
                premierNombre = 0;
                deuxiemeNombre = 0;
                operateur = "";
                nouveauNombre = false;
                tvResultat.setText("0");
                tvExpression.setText("");
            }
        });

        // -- Bouton +/- (changer le signe) --
        btnSigne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!affichageActuel.isEmpty() && !affichageActuel.equals("0")) {
                    double nombre = Double.parseDouble(affichageActuel);
                    nombre = -nombre; // Inverser le signe
                    affichageActuel = formaterNombre(nombre);
                    tvResultat.setText(affichageActuel);
                }
            }
        });

        // -- Bouton % (pourcentage) --
        btnPourcent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!affichageActuel.isEmpty()) {
                    double nombre = Double.parseDouble(affichageActuel);
                    nombre = nombre / 100; // Diviser par 100
                    affichageActuel = formaterNombre(nombre);
                    tvResultat.setText(affichageActuel);
                }
            }
        });
    }

    // ===== ÉTAPE 4 : Les fonctions utilitaires =====

    /**
     * Fait le calcul selon l'opérateur choisi.
     * Reçoit deux nombres et un opérateur, retourne le résultat.
     */
    private double calculer(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0) {
                    // ⚠️ On ne divise pas par zéro !
                    tvResultat.setText("Erreur");
                    return 0;
                }
                return a / b;
            default: return 0;
        }
    }

    /**
     * Formate un nombre pour l'affichage :
     * - Si le résultat est un entier (ex: 5.0), affiche "5" (pas "5.0")
     * - Sinon affiche le nombre décimal normalement (ex: "3.14")
     */
    private String formaterNombre(double nombre) {
        if (nombre == (long) nombre) {
            return String.valueOf((long) nombre);
        } else {
            return String.valueOf(nombre);
        }
    }
}