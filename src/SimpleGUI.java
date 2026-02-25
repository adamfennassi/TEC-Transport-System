import tec.*;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Interface graphique Swing pour la simulation du système de transport.
 * <p>
 * Permet de visualiser et contrôler un autobus avec ses passagers.
 * Fonctionnalités :
 * <ul>
 *   <li>Ajout de passagers avec nom et destination</li>
 *   <li>Avancement aux arrêts suivants</li>
 *   <li>Visualisation de l'état du bus et des passagers</li>
 *   <li>Gestion des erreurs avec popups</li>
 * </ul>
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class SimpleGUI extends JFrame {
    
    private static final long serialVersionUID = 1L;
    
    // Composants principaux
    private Autobus bus;
    private List<PassagerStandard> tousLesPassagers;
    
    // Panneaux d'affichage
    private JPanel busPanel;
    private JPanel passagersPanel;
    private JTextArea logArea;
    
    // Labels d'état
    private JLabel arretLabel;
    private JLabel placesAssisesLabel;
    private JLabel placesDeboutLabel;
    private JLabel totalPassagersLabel;
    
    // Champs de saisie
    private JTextField nomField;
    private JSpinner destinationSpinner;
    private JComboBox<String> arretComboBox;
    
    // Boutons
    private JButton ajouterButton;
    private JButton arretSuivantButton;
    private JButton resetButton;
    
    // Configuration du bus
    private static final int CAPACITE_ASSISE = 5;
    private static final int CAPACITE_DEBOUT = 10;
    private static final int NB_ARRETS_MAX = 20;
    
    /**
     * Constructeur initialisant l'interface graphique.
     */
    public SimpleGUI() {
        super("Système de Transport TEC - Simulation");
        initComponents();
        initBus();
        setupLayout();
        setupListeners();
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setVisible(true);
        
        log("🚌 Système initialisé - Bus créé avec " + CAPACITE_ASSISE + 
            " places assises et " + CAPACITE_DEBOUT + " places debout");
    }
    
    /**
     * Initialise le bus et la liste des passagers.
     */
    private void initBus() {
        bus = new Autobus(CAPACITE_ASSISE, CAPACITE_DEBOUT);
        tousLesPassagers = new ArrayList<>();
        updateDisplay();
    }
    
    /**
     * Initialise tous les composants de l'interface.
     */
    private void initComponents() {
        // Labels d'état
        arretLabel = new JLabel("Arrêt: 0");
        arretLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        
        placesAssisesLabel = new JLabel();
        placesDeboutLabel = new JLabel();
        totalPassagersLabel = new JLabel();
        
        // Champs de saisie
        nomField = new JTextField(15);
        nomField.setToolTipText("Entrez le nom du passager");
        
        SpinnerNumberModel spinnerModel = new SpinnerNumberModel(5, 1, NB_ARRETS_MAX, 1);
        destinationSpinner = new JSpinner(spinnerModel);
        destinationSpinner.setToolTipText("Sélectionnez l'arrêt de destination");
        
        String[] arrets = new String[NB_ARRETS_MAX];
        for (int i = 0; i < NB_ARRETS_MAX; i++) {
            arrets[i] = "Arrêt " + (i + 1);
        }
        arretComboBox = new JComboBox<>(arrets);
        
        // Boutons
        ajouterButton = new JButton("🚶 Ajouter Passager");
        ajouterButton.setBackground(new Color(76, 175, 80));
        ajouterButton.setForeground(Color.WHITE);
        ajouterButton.setFocusPainted(false);
        
        arretSuivantButton = new JButton("▶️ Arrêt Suivant");
        arretSuivantButton.setBackground(new Color(33, 150, 243));
        arretSuivantButton.setForeground(Color.WHITE);
        arretSuivantButton.setFocusPainted(false);
        
        resetButton = new JButton("🔄 Réinitialiser");
        resetButton.setBackground(new Color(244, 67, 54));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFocusPainted(false);
        
        // Panneaux
        busPanel = new JPanel();
        busPanel.setBackground(new Color(255, 248, 225));
        
        passagersPanel = new JPanel();
        passagersPanel.setLayout(new BoxLayout(passagersPanel, BoxLayout.Y_AXIS));
        passagersPanel.setBackground(Color.WHITE);
        
        // Zone de log
        logArea = new JTextArea(8, 50);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(38, 50, 56));
        logArea.setForeground(new Color(178, 235, 242));
    }
    
    /**
     * Configure la disposition des composants.
     */
    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));
        
        // === PANNEAU NORD - Contrôles ===
        JPanel northPanel = new JPanel(new BorderLayout(10, 10));
        northPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panneau d'ajout de passager
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addPanel.setBorder(BorderFactory.createTitledBorder("Ajouter un passager"));
        addPanel.add(new JLabel("Nom:"));
        addPanel.add(nomField);
        addPanel.add(new JLabel("Destination:"));
        addPanel.add(destinationSpinner);
        addPanel.add(ajouterButton);
        
        // Panneau de contrôle
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        controlPanel.add(arretSuivantButton);
        controlPanel.add(resetButton);
        
        northPanel.add(addPanel, BorderLayout.CENTER);
        northPanel.add(controlPanel, BorderLayout.EAST);
        
        // === PANNEAU CENTRAL - État du bus ===
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        // État du bus
        JPanel statusPanel = new JPanel(new GridLayout(2, 2, 10, 5));
        statusPanel.setBorder(BorderFactory.createTitledBorder("État du Bus"));
        statusPanel.add(arretLabel);
        statusPanel.add(placesAssisesLabel);
        statusPanel.add(totalPassagersLabel);
        statusPanel.add(placesDeboutLabel);
        
        // Visualisation du bus
        busPanel.setBorder(BorderFactory.createTitledBorder("Visualisation du Bus"));
        busPanel.setPreferredSize(new Dimension(400, 150));
        
        // Liste des passagers
        JScrollPane passagersScroll = new JScrollPane(passagersPanel);
        passagersScroll.setBorder(BorderFactory.createTitledBorder("Liste des Passagers"));
        passagersScroll.setPreferredSize(new Dimension(300, 200));
        
        centerPanel.add(statusPanel, BorderLayout.NORTH);
        centerPanel.add(busPanel, BorderLayout.CENTER);
        centerPanel.add(passagersScroll, BorderLayout.EAST);
        
        // === PANNEAU SUD - Logs ===
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createTitledBorder("Journal d'événements"));
        logScroll.setPreferredSize(new Dimension(800, 150));
        
        add(northPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(logScroll, BorderLayout.SOUTH);
    }
    
    /**
     * Configure les écouteurs d'événements.
     */
    private void setupListeners() {
        ajouterButton.addActionListener(e -> ajouterPassager());
        arretSuivantButton.addActionListener(e -> allerArretSuivant());
        resetButton.addActionListener(e -> reset());
        
        // Permettre l'ajout avec Entrée
        nomField.addActionListener(e -> ajouterPassager());
    }
    
    /**
     * Ajoute un nouveau passager au bus.
     */
    private void ajouterPassager() {
        String nom = nomField.getText().trim();
        
        if (nom.isEmpty()) {
            showError("Veuillez entrer un nom pour le passager");
            return;
        }
        
        int destination = (Integer) destinationSpinner.getValue();
        
        if (destination <= bus.getArretActuel()) {
            showError("La destination doit être supérieure à l'arrêt actuel (" + 
                     bus.getArretActuel() + ")");
            return;
        }
        
        try {
            PassagerStandard passager = new PassagerStandard(nom, destination);
            passager.monterDans(bus);
            tousLesPassagers.add(passager);
            
            log("✅ " + nom + " est monté(e) dans le bus (destination: arrêt " + 
                destination + ") - " + (passager.estAssis() ? "ASSIS" : "DEBOUT"));
            
            nomField.setText("");
            updateDisplay();
            
        } catch (UsagerInvalideException e) {
            showError("Impossible de monter: " + e.getMessage());
            log("❌ " + nom + " n'a pas pu monter: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            showError("Erreur de paramètre: " + e.getMessage());
        }
    }
    
    /**
     * Avance le bus à l'arrêt suivant.
     */
    private void allerArretSuivant() {
        int arretAvant = bus.getArretActuel();
        int passagersAvant = bus.getNombrePassagers();
        
        try {
            bus.allerArretSuivant();
            
            int passagersApres = bus.getNombrePassagers();
            int descendus = passagersAvant - passagersApres;
            
            log("📍 Arrivée à l'arrêt " + bus.getArretActuel());
            
            if (descendus > 0) {
                log("   🚶 " + descendus + " passager(s) descendu(s)");
            }
            
            // Identifier les passagers qui sont descendus
            for (PassagerStandard p : tousLesPassagers) {
                if (p.getDestination() == bus.getArretActuel() && p.estDehors()) {
                    log("   → " + p.nom() + " est descendu(e) à destination");
                }
            }
            
            updateDisplay();
            
        } catch (UsagerInvalideException e) {
            showError("Erreur lors du changement d'arrêt: " + e.getMessage());
        }
    }
    
    /**
     * Réinitialise la simulation.
     */
    private void reset() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Voulez-vous vraiment réinitialiser la simulation?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            initBus();
            logArea.setText("");
            log("🔄 Simulation réinitialisée");
        }
    }
    
    /**
     * Met à jour l'affichage de l'interface.
     */
    private void updateDisplay() {
        // Mise à jour des labels
        arretLabel.setText("📍 Arrêt: " + bus.getArretActuel());
        placesAssisesLabel.setText("🪑 Places assises: " + 
            bus.getPlacesAssisesLibres() + "/" + bus.getCapaciteAssise() + " libres");
        placesDeboutLabel.setText("🧍 Places debout: " + 
            bus.getPlacesDeboutLibres() + "/" + bus.getCapaciteDebout() + " libres");
        totalPassagersLabel.setText("👥 Total passagers: " + bus.getNombrePassagers());
        
        // Mise à jour de la visualisation du bus
        updateBusVisualization();
        
        // Mise à jour de la liste des passagers
        updatePassagersList();
    }
    
    /**
     * Met à jour la visualisation graphique du bus.
     */
    private void updateBusVisualization() {
        busPanel.removeAll();
        busPanel.setLayout(new GridLayout(2, 1, 5, 5));
        
        // Ligne des places assises
        JPanel assisPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        assisPanel.add(new JLabel("Assis: "));
        
        List<Passager> assis = bus.getPassagersAssis();
        for (int i = 0; i < bus.getCapaciteAssise(); i++) {
            JLabel seat = new JLabel();
            seat.setPreferredSize(new Dimension(60, 40));
            seat.setHorizontalAlignment(SwingConstants.CENTER);
            seat.setOpaque(true);
            seat.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            
            if (i < assis.size()) {
                seat.setText(assis.get(i).nom());
                seat.setBackground(new Color(139, 195, 74));
                seat.setToolTipText(assis.get(i).nom() + " → Arrêt " + assis.get(i).getDestination());
            } else {
                seat.setText("🪑");
                seat.setBackground(new Color(200, 230, 201));
            }
            assisPanel.add(seat);
        }
        
        // Ligne des places debout
        JPanel deboutPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        deboutPanel.add(new JLabel("Debout: "));
        
        List<Passager> debout = bus.getPassagersDebout();
        for (int i = 0; i < bus.getCapaciteDebout(); i++) {
            JLabel stand = new JLabel();
            stand.setPreferredSize(new Dimension(60, 40));
            stand.setHorizontalAlignment(SwingConstants.CENTER);
            stand.setOpaque(true);
            stand.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            
            if (i < debout.size()) {
                stand.setText(debout.get(i).nom());
                stand.setBackground(new Color(255, 183, 77));
                stand.setToolTipText(debout.get(i).nom() + " → Arrêt " + debout.get(i).getDestination());
            } else {
                stand.setText("🧍");
                stand.setBackground(new Color(255, 224, 178));
            }
            deboutPanel.add(stand);
        }
        
        busPanel.add(assisPanel);
        busPanel.add(deboutPanel);
        busPanel.revalidate();
        busPanel.repaint();
    }
    
    /**
     * Met à jour la liste des passagers.
     */
    private void updatePassagersList() {
        passagersPanel.removeAll();
        
        for (PassagerStandard p : tousLesPassagers) {
            JPanel pPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            pPanel.setMaximumSize(new Dimension(280, 35));
            pPanel.setBackground(Color.WHITE);
            
            String etat;
            Color couleur;
            
            if (p.estAssis()) {
                etat = "🪑 ASSIS";
                couleur = new Color(139, 195, 74);
            } else if (p.estDebout()) {
                etat = "🧍 DEBOUT";
                couleur = new Color(255, 183, 77);
            } else {
                etat = "🚶 DEHORS";
                couleur = new Color(158, 158, 158);
            }
            
            JLabel label = new JLabel(p.nom() + " → Arrêt " + p.getDestination());
            label.setFont(new Font("SansSerif", Font.PLAIN, 12));
            
            JLabel etatLabel = new JLabel(etat);
            etatLabel.setOpaque(true);
            etatLabel.setBackground(couleur);
            etatLabel.setForeground(Color.WHITE);
            etatLabel.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
            
            pPanel.add(label);
            pPanel.add(etatLabel);
            passagersPanel.add(pPanel);
        }
        
        passagersPanel.revalidate();
        passagersPanel.repaint();
    }
    
    /**
     * Affiche un message d'erreur.
     *
     * @param message le message à afficher
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", 
            JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Ajoute un message au journal.
     *
     * @param message le message à logger
     */
    private void log(String message) {
        logArea.append("[" + java.time.LocalTime.now().toString().substring(0, 8) + "] " + 
                      message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
    
    /**
     * Point d'entrée de l'application graphique.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        // Utiliser le Look and Feel du système
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Utiliser le L&F par défaut
        }
        
        // Lancer l'interface dans le thread EDT
        SwingUtilities.invokeLater(() -> new SimpleGUI());
    }
}
