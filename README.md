# 🚌 Projet TEC - Système de Transport en Commun

## Partie Finale - Version Complète avec Tests Avancés et Qualité

**Auteur:** Adam Fennassi  
**Version:** 1.0.0  
**Date:** Décembre 2024

---

## 📋 Table des Matières

1. [Description du Projet](#-description-du-projet)
2. [Structure du Projet](#-structure-du-projet)
3. [Architecture](#-architecture)
4. [Installation](#-installation)
5. [Utilisation](#-utilisation)
6. [Tests](#-tests)
7. [Couverture de Code](#-couverture-de-code)
8. [Analyse Sonar](#-analyse-sonar)
9. [Interface Graphique](#-interface-graphique)
10. [Corrections et Améliorations](#-corrections-et-améliorations)

---

## 📖 Description du Projet

Ce projet implémente un système de simulation de transport en commun (TEC) permettant de modéliser :
- **Un autobus** avec des places assises et debout
- **Des passagers** qui montent, se déplacent et descendent à leur destination
- **Des arrêts** successifs avec gestion automatique des passagers

### Fonctionnalités Principales

✅ Gestion des capacités (places assises/debout)  
✅ Montée automatique des passagers (assis prioritaire)  
✅ Descente automatique à destination  
✅ Changement de position (debout → assis quand disponible)  
✅ Validation des paramètres avec exceptions appropriées  
✅ Interface graphique Swing  

---

## 📁 Structure du Projet

```
partie_finale/
├── 📄 pom.xml                          # Configuration Maven
├── 📄 README.md                        # Documentation
│
├── 📂 src/
│   ├── 📄 Simple.java                  # Programme principal console
│   ├── 📄 SimpleGUI.java               # Interface graphique Swing
│   │
│   ├── 📂 tec/                         # Package transport
│   │   ├── Transport.java              # Interface Transport
│   │   ├── Bus.java                    # Interface Bus
│   │   ├── Passager.java               # Interface Passager
│   │   ├── Usager.java                 # Interface Usager
│   │   ├── Autobus.java                # Implémentation Bus
│   │   ├── PassagerStandard.java       # Implémentation Passager
│   │   └── UsagerInvalideException.java
│   │
│   ├── 📂 etatPassager/                # Package états
│   │   ├── IEtatPassager.java          # Interface état
│   │   └── EtatPassager.java           # Implémentation
│   │
│   └── 📂 jauge/                       # Package jauge
│       ├── IJauge.java                 # Interface jauge
│       └── JaugeNaturel.java           # Implémentation
│
├── 📂 test/
│   ├── 📂 tec/
│   │   ├── PassagerStandardMockitoTest.java  # Tests Mockito
│   │   ├── AutobusMockitoTest.java           # Tests Mockito
│   │   └── IntegrationTest.java              # Tests d'intégration
│   │
│   ├── 📂 etatPassager/
│   │   └── EtatPassagerTest.java
│   │
│   ├── 📂 jauge/
│   │   └── JaugeNaturelTest.java
│   │
│   └── 📂 Faux/                        # Objets mock manuels
│       ├── FauxPassager.java
│       ├── FauxBusVide.java
│       ├── FauxBusAssis.java
│       ├── FauxBusDebout.java
│       └── FauxBusPlein.java
│
├── 📂 coverage/                        # Rapports JaCoCo (généré)
└── 📂 sonar/                           # Rapports Sonar (généré)
```

---

## 🏗 Architecture

### Diagramme de Classes

```
                    ┌─────────────┐
                    │  Transport  │
                    │ (interface) │
                    └──────┬──────┘
                           │
                           ▼
┌─────────────┐    ┌─────────────┐    ┌─────────────┐
│    Bus      │◄───│   Autobus   │───►│  Passager   │
│ (interface) │    │   (class)   │    │ (interface) │
└─────────────┘    └─────────────┘    └──────┬──────┘
                                             │
                                             ▼
┌─────────────┐                     ┌─────────────────┐
│   Usager    │◄────────────────────│PassagerStandard │
│ (interface) │                     │    (class)      │
└─────────────┘                     └────────┬────────┘
                                             │
                                             ▼
                                    ┌─────────────────┐
                                    │  EtatPassager   │
                                    │    (class)      │
                                    └─────────────────┘
```

### Interfaces et Classes

| Classe/Interface | Description |
|------------------|-------------|
| `Transport` | Interface pour les transports avec gestion des arrêts |
| `Bus` | Interface définissant les opérations sur un bus |
| `Passager` | Interface définissant le comportement d'un passager |
| `Usager` | Interface pour monter dans un transport |
| `Autobus` | Implémentation complète d'un bus |
| `PassagerStandard` | Passager avec destination et comportement standard |
| `EtatPassager` | Gestion des états (ASSIS, DEBOUT, DEHORS) |
| `JaugeNaturel` | Jauge avec valeurs min/max et états colorés |

---

## 🚀 Installation

### Prérequis

- **Java 17** ou supérieur
- **Maven 3.6+**
- **IDE** : IntelliJ IDEA, Eclipse, ou VS Code

### Compilation

```bash
# Cloner ou copier le projet
cd partie_finale

# Compiler le projet
mvn compile

# Créer le JAR
mvn package
```

### Exécution

```bash
# Programme console
mvn exec:java -Dexec.mainClass="Simple"

# Ou avec le JAR
java -jar target/partie-finale-1.0.0.jar

# Interface graphique
java -cp target/classes SimpleGUI
```

---

## 💻 Utilisation

### Programme Console

Le programme `Simple.java` démontre un scénario complet :

```java
// Création du bus
Autobus serenity = new Autobus(2, 3);

// Création des passagers
PassagerStandard kaylee = new PassagerStandard("Kaylee", 5);
PassagerStandard jayne = new PassagerStandard("Jayne", 4);

// Montée des passagers
kaylee.monterDans(serenity);
jayne.monterDans(serenity);

// Avancement aux arrêts
serenity.allerArretSuivant();
```

### Sortie Attendue

```
╔══════════════════════════════════════════════════╗
║     SIMULATION DE TRANSPORT EN COMMUN            ║
╚══════════════════════════════════════════════════╝

🚌 Création du bus 'Serenity'
   Capacité: 2 places assises, 3 places debout
──────────────────────────────────────────────────

📍 ARRÊT 1
   État du bus: [arret:1, assis:0/2, debout:0/3]

   🚶 Kaylee monte dans le bus...
   Kaylee assis
...
```

---

## 🧪 Tests

### Exécution des Tests

```bash
# Tous les tests
mvn test

# Tests avec rapport détaillé
mvn test -Dsurefire.useFile=false

# Tests d'une classe spécifique
mvn test -Dtest=AutobusMockitoTest
```

### Types de Tests

| Catégorie | Fichiers | Description |
|-----------|----------|-------------|
| **Mockito** | `*MockitoTest.java` | Tests avec mocks Mockito |
| **Intégration** | `IntegrationTest.java` | Tests du système complet |
| **Unitaires** | `EtatPassagerTest.java`, `JaugeNaturelTest.java` | Tests de composants |
| **Faux objets** | `Faux/*.java` | Doubles de test manuels |

### Tests Mockito Clés

```java
// PassagerStandardMockitoTest.java
@Test
public void testMonterDansBusAvecPlaceAssise() {
    Bus mockBus = Mockito.mock(Bus.class);
    when(mockBus.aPlaceAssise()).thenReturn(true);
    
    PassagerStandard p = new PassagerStandard("Alice", 5);
    p.monterDans(mockBus);
    
    verify(mockBus).demanderPlaceAssise(p);
}

// AutobusMockitoTest.java
@Test
public void testDemanderPlaceAssise() {
    Passager mockPassager = Mockito.mock(Passager.class);
    Autobus bus = new Autobus(10, 20);
    
    bus.demanderPlaceAssise(mockPassager);
    
    verify(mockPassager).accepterPlaceAssise();
    assertTrue(bus.aPlaceAssise());
}
```

---

## 📊 Couverture de Code

### Génération du Rapport

```bash
# Exécuter les tests avec couverture
mvn test jacoco:report

# Le rapport est généré dans coverage/index.html
```

### Objectifs de Couverture

| Classe | Objectif | Branches Couvertes |
|--------|----------|-------------------|
| `PassagerStandard` | >80% | ✅ Toutes les branches principales |
| `Autobus` | >80% | ✅ Montée, descente, changement |
| `EtatPassager` | 100% | ✅ Tous les états |
| `JaugeNaturel` | 100% | ✅ Tous les états |

### Branches Testées

#### PassagerStandard
- ✅ État initial (dehors)
- ✅ Montée avec place assise
- ✅ Montée avec place debout uniquement
- ✅ Tentative de montée dans bus plein
- ✅ Passager déjà monté
- ✅ Descente à destination
- ✅ Changement debout → assis

#### Autobus
- ✅ Bus vide
- ✅ Bus plein (assis uniquement)
- ✅ Bus plein (debout uniquement)
- ✅ Bus complètement plein
- ✅ Passager null
- ✅ Passager déjà dans le bus
- ✅ Changement de position
- ✅ Notification des arrêts

---

## 🔍 Analyse Sonar

### Configuration

```bash
# Lancer l'analyse Sonar (nécessite un serveur Sonar)
mvn sonar:sonar -Psonar
```

### Corrections Effectuées

#### 🐛 Bugs Corrigés

| Issue | Description | Correction |
|-------|-------------|------------|
| Null checks | Paramètres non validés | Ajout `Objects.requireNonNull()` |
| Concurrent modification | Modification pendant itération | Copie de liste avant itération |

#### 🔧 Code Smells Corrigés

| Issue | Description | Correction |
|-------|-------------|------------|
| Duplication | Code répété | Factorisation en méthodes |
| Complexité | Méthodes trop complexes | Simplification logique |
| Naming | Noms non conventionnels | Renommage selon conventions Java |

#### 🛡️ Sécurité

| Issue | Description | Correction |
|-------|-------------|------------|
| Input validation | Entrées non validées | Validation des paramètres |
| Immutabilité | Listes modifiables exposées | `Collections.unmodifiableList()` |

---

## 🖥️ Interface Graphique

### Lancement

```bash
java -cp target/classes SimpleGUI
```

### Fonctionnalités

1. **Ajout de passager**
   - Saisie du nom
   - Sélection de la destination (spinner)
   - Bouton "Ajouter Passager"

2. **Contrôle du bus**
   - Bouton "Arrêt Suivant"
   - Bouton "Réinitialiser"

3. **Affichage**
   - État du bus (arrêt actuel, places libres)
   - Visualisation graphique des places
   - Liste des passagers avec leur état
   - Journal des événements

### Scénarios Fonctionnels

| # | Scénario | Résultat Attendu |
|---|----------|------------------|
| 1 | Monter 5 passagers, bus capacité 10 | ✅ Tous montent |
| 2 | Monter 15 passagers, bus capacité 10 | ⚠️ 5 refusés (popup) |
| 3 | Passager descend à destination | ✅ État passe à "DEHORS" |
| 4 | Debout → Assis quand place libre | ✅ Changement automatique |
| 5 | Erreur affichée | ✅ Popup avec message |

### Captures d'écran

L'interface affiche :
- 🟢 Passagers assis (vert)
- 🟠 Passagers debout (orange)
- ⬜ Places libres
- 📝 Journal des événements en temps réel

---

## ✨ Corrections et Améliorations

### Par rapport aux parties précédentes

1. **Validation des paramètres**
   - Nom non null/vide pour PassagerStandard
   - Destination positive
   - Capacités non négatives pour Autobus

2. **Immutabilité**
   - `EtatPassager` immuable
   - Listes retournées non modifiables

3. **Documentation**
   - Javadoc complète
   - README détaillé

4. **Tests**
   - Couverture >80%
   - Tests Mockito
   - Tests d'intégration

5. **Interface graphique**
   - Application Swing complète
   - Visualisation en temps réel

---

## 📝 Dépendances

```xml
<dependencies>
    <dependency>
        <groupId>junit</groupId>
        <artifactId>junit</artifactId>
        <version>4.13.2</version>
    </dependency>
    <dependency>
        <groupId>org.mockito</groupId>
        <artifactId>mockito-core</artifactId>
        <version>5.8.0</version>
    </dependency>
    <dependency>
        <groupId>org.assertj</groupId>
        <artifactId>assertj-core</artifactId>
        <version>3.24.2</version>
    </dependency>
</dependencies>
```

---

## 📞 Contact

**Adam Fennassi**  
Projet réalisé dans le cadre du cours de Programmation Orientée Objet  
Décembre 2024

---

## 📜 Licence

Ce projet est réalisé à des fins éducatives.
