package com.inscription;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.kordamp.ikonli.Ikon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class App extends Application {

    private TextField champNom;
    private TextField champPrenom;
    private TextField champEmail;
    private TextField champTelephone;
    private ToggleGroup groupeSexe;
    private RadioButton radioMasculin;
    private RadioButton radioFeminin;
    private ComboBox<String> comboActivite;
    private Button boutonValider;
    private Button boutonEffacer;
    private Label message;

    @Override
    public void start(Stage stage) {
        // --- Titre ---
        Label titre = new Label("Formulaire d'inscription",
                new FontIcon(FontAwesomeSolid.USER_PLUS));
        titre.getStyleClass().add("titre");

        Label sousTitre = new Label("Renseignez vos informations pour rejoindre une activité");
        sousTitre.getStyleClass().add("sous-titre");

        // --- Champs de saisie ---
        champNom = new TextField();
        champNom.setPromptText("Ex : TCHOUA");
        champPrenom = new TextField();
        champPrenom.setPromptText("Ex : Alain");
        champEmail = new TextField();
        champEmail.setPromptText("Ex : alain@gmail.com");
        champTelephone = new TextField();
        champTelephone.setPromptText("Ex : 699000000");

        // --- Sexe ---
        groupeSexe = new ToggleGroup();
        radioMasculin = new RadioButton("Masculin");
        radioMasculin.setToggleGroup(groupeSexe);
        radioFeminin = new RadioButton("Féminin");
        radioFeminin.setToggleGroup(groupeSexe);
        HBox boiteSexe = new HBox(25, radioMasculin, radioFeminin);
        boiteSexe.setAlignment(Pos.CENTER_LEFT);

        // --- Activité ---
        comboActivite = new ComboBox<>();
        comboActivite.getItems().addAll("Informatique", "Sport", "Musique", "Art", "Lecture");
        comboActivite.setPromptText("Choisir une activité");
        comboActivite.setMaxWidth(Double.MAX_VALUE);
        // Affiche à nouveau "Choisir une activité" quand la sélection est vidée
        comboActivite.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "Choisir une activité" : item);
            }
        });

        // --- Grille ---
        GridPane grille = new GridPane();
        grille.setHgap(15);
        grille.setVgap(16);
        ColumnConstraints colonneEtiquette = new ColumnConstraints();
        colonneEtiquette.setMinWidth(110);
        ColumnConstraints colonneChamp = new ColumnConstraints();
        colonneChamp.setHgrow(Priority.ALWAYS);
        grille.getColumnConstraints().addAll(colonneEtiquette, colonneChamp);

        grille.add(creerEtiquette("Nom", FontAwesomeSolid.USER), 0, 0);
        grille.add(champNom, 1, 0);
        grille.add(creerEtiquette("Prénom", FontAwesomeSolid.ID_CARD), 0, 1);
        grille.add(champPrenom, 1, 1);
        grille.add(creerEtiquette("E-mail", FontAwesomeSolid.ENVELOPE), 0, 2);
        grille.add(champEmail, 1, 2);
        grille.add(creerEtiquette("Téléphone", FontAwesomeSolid.PHONE), 0, 3);
        grille.add(champTelephone, 1, 3);
        grille.add(creerEtiquette("Sexe", FontAwesomeSolid.VENUS_MARS), 0, 4);
        grille.add(boiteSexe, 1, 4);
        grille.add(creerEtiquette("Activité", FontAwesomeSolid.CLIPBOARD_LIST), 0, 5);
        grille.add(comboActivite, 1, 5);

        // --- Zone de message (cachée au départ) ---
        message = new Label();
        message.setWrapText(true);
        message.setMaxWidth(Double.MAX_VALUE);
        message.setVisible(false);
        message.setManaged(false);

        // --- Boutons et actions ---
        boutonValider = new Button("Valider", new FontIcon(FontAwesomeSolid.CHECK));
        boutonValider.getStyleClass().add("bouton-principal");
        boutonValider.setOnAction(e -> valider());

        boutonEffacer = new Button("Effacer", new FontIcon(FontAwesomeSolid.ERASER));
        boutonEffacer.getStyleClass().add("bouton-secondaire");
        boutonEffacer.setOnAction(e -> effacer());

        HBox boiteBoutons = new HBox(12, boutonValider, boutonEffacer);
        boiteBoutons.setAlignment(Pos.CENTER_RIGHT);

        // --- Assemblage ---
        VBox carte = new VBox(20, titre, sousTitre, grille, message, boiteBoutons);
        carte.getStyleClass().add("carte");
        carte.setMaxWidth(540);
        carte.setMaxHeight(Region.USE_PREF_SIZE);

        StackPane racine = new StackPane(carte);
        racine.getStyleClass().add("fond");
        racine.setPadding(new Insets(30));

        Scene scene = new Scene(racine, 680, 760);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        stage.setTitle("Formulaire d'inscription");
        stage.setScene(scene);
        stage.show();
    }

    // ---------- Actions ----------

    private void valider() {
        retirerErreurs();

        // 1. Récupérer les informations saisies
        String nom = champNom.getText().trim();
        String prenom = champPrenom.getText().trim();
        String email = champEmail.getText().trim();
        String activite = comboActivite.getValue();

        // 2. Vérifier les champs obligatoires
        if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty()) {
            if (nom.isEmpty()) marquerErreur(champNom);
            if (prenom.isEmpty()) marquerErreur(champPrenom);
            if (email.isEmpty()) marquerErreur(champEmail);
            afficherMessage("Veuillez compléter le nom, le prénom et l'adresse e-mail.",
                    "message-erreur");
            return;
        }

        // 3. Vérification facultative : l'e-mail contient @
        if (!email.contains("@")) {
            marquerErreur(champEmail);
            afficherMessage("L'adresse e-mail doit contenir le caractère @.",
                    "message-erreur");
            return;
        }

        // 4. Tout est correct : message de confirmation
        String texte = "INSCRIPTION ENREGISTRÉE !\n"
                + "Nom : " + nom + "\n"
                + "Prénom : " + prenom + "\n"
                + "E-mail : " + email + "\n"
                + "Activité : " + (activite == null ? "Non choisie" : activite) + "\n"
                + "Bienvenue " + prenom + " !";
        afficherMessage(texte, "message-succes");
    }

    private void effacer() {
        champNom.clear();
        champPrenom.clear();
        champEmail.clear();
        champTelephone.clear();
        groupeSexe.selectToggle(null);
        comboActivite.setValue(null);
        retirerErreurs();
        message.setVisible(false);
        message.setManaged(false);
    }

    // ---------- Méthodes utilitaires ----------

    private void afficherMessage(String texte, String styleClasse) {
        message.getStyleClass().removeAll("message-erreur", "message-succes");
        message.getStyleClass().add(styleClasse);
        message.setText(texte);
        message.setVisible(true);
        message.setManaged(true);
    }

    private void marquerErreur(TextField champ) {
        champ.getStyleClass().add("champ-erreur");
    }

    private void retirerErreurs() {
        champNom.getStyleClass().remove("champ-erreur");
        champPrenom.getStyleClass().remove("champ-erreur");
        champEmail.getStyleClass().remove("champ-erreur");
    }

    private Label creerEtiquette(String texte, Ikon icone) {
        Label etiquette = new Label(texte, new FontIcon(icone));
        etiquette.getStyleClass().add("etiquette-champ");
        return etiquette;
    }

    public static void main(String[] args) {
        launch();
    }
}