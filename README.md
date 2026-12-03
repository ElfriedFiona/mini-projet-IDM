# Mini-projet IDM — SignaConnect

Chaîne d'ingénierie dirigée par les modèles (IDM) appliquée au thème SignaConnect : métamodèle Ecore avec contraintes OCL, langage textuel Xtext, transformation ATL et génération de code Acceleo.

Projet réalisé dans le cadre du cours *Ingénierie des Modèles* (EPD-HSE-5081, chapitres 3 à 7).

## Contenu du dépôt

```
mini-projet-signaconnect/
├── signaconnect.ecore                        métamodèle source
├── contraintes.ocl                           contraintes OCL du métamodèle
├── exemple_catalogue.xmi                     modèle d'instance conforme
├── SignaConnect.xtext                        grammaire Xtext
├── exemple_catalogue.sc                      exemple de texte conforme
├── appcatalog.ecore                          métamodèle cible
├── SignaConnect2App.atl                      transformation ATL
├── generateCatalogue.mtl                     module de génération Acceleo
├── sortie_attendue_catalogue.generated.js    résultat attendu de la génération
└── Rapport_mini-projet_SignaConnect.docx     rapport et grille d'auto-évaluation
```

## Prérequis

- Eclipse Modeling Tools, avec les plug-ins EMF, Ecore Tools, OCL, Xtext, ATL et Acceleo.
- Java JDK.
- Node.js (facultatif) pour vérifier la syntaxe du JavaScript généré.

## Organisation des projets Eclipse

| Projet | Type | Contenu |
|---|---|---|
| `signaconnect.metamodel` | Empty EMF Project | `signaconnect.ecore`, `contraintes.ocl`, `exemple_catalogue.xmi` |
| `org.signaconnect.dsl` | Xtext Project | `SignaConnect.xtext`, puis `exemple_catalogue.sc` |
| `signaconnect.transfo` | Projet général | `SignaConnect2App.atl`, `appcatalog.ecore`, `signaconnect.ecore`, `exemple_catalogue.xmi` |
| `signaconnect.gen` | Acceleo Project | `generateCatalogue.mtl`, `appcatalog.ecore`, `model/catalogue_app.xmi` |

Dans `signaconnect.gen`, les fichiers sont placés ainsi :

```
signaconnect.gen/
├── src/
│   ├── appcatalog.ecore
│   └── signaconnect/gen/
│       ├── generateCatalogue.mtl
│       └── GenerateCatalogue.java      (créé automatiquement par Acceleo)
└── model/
    └── catalogue_app.xmi
```

## Exécution

### 1. Métamodèle et contraintes OCL

1. Créez un EMF Generator Model à partir de `signaconnect.ecore` (clic droit > New > Other > EMF Generator Model).
2. Clic droit sur le `.genmodel` > **Generate All**.
3. Rattachez les contraintes de `contraintes.ocl` au métamodèle (chapitre 3, section 3.5 du cours).
4. Clic droit sur `exemple_catalogue.xmi` > **Validate**.

Résultat attendu : aucune erreur sur le modèle d'exemple.

### 2. Langage textuel Xtext

1. Créez un projet Xtext (extension `sc`, grammaire `org.signaconnect.dsl.SignaConnect`).
2. Remplacez le contenu de la grammaire par `SignaConnect.xtext`.
3. Clic droit sur le fichier `.xtext` > **Run As > Generate Xtext Artifacts**. Si cette entrée est absente, utilisez **Run As > MWE2 Workflow** sur le fichier `.mwe2` du projet.
4. Clic droit sur le projet > **Run As > Eclipse Application**, puis créez `exemple_catalogue.sc` dans la fenêtre ouverte, avec le contenu fourni.

Résultat attendu : aucun soulignement d'erreur dans le texte d'exemple.

### 3. Transformation ATL

1. Clic droit sur `SignaConnect2App.atl` > **Run As > Run Configurations > ATL Launch**.
2. Associez :
   - le métamodèle source `SignaConnect` à `signaconnect.ecore` ;
   - le métamodèle cible `AppCatalog` à `appcatalog.ecore` ;
   - le modèle d'entrée à `exemple_catalogue.xmi` ;
   - le modèle de sortie à `catalogue_app.xmi`.
3. Lancez la configuration, puis placez `catalogue_app.xmi` dans `signaconnect.gen/model/`.

Résultat attendu : un `Catalog` (langue `lsf`), deux `Categorie`, trois `Entree` (bonjour, merci, maman) et une `Sequence` (salut) dont les entrées sont, dans l'ordre, bonjour puis merci.

### 4. Génération Acceleo

1. Clic droit sur `generateCatalogue.mtl` > **Acceleo > Generate**.
2. Renseignez le modèle `model/catalogue_app.xmi` et le template `main`.
3. Le fichier `catalogue.generated.js` est créé à la racine du projet.

Ne lancez pas `GenerateCatalogue.java` avec **Run As > Java Application** : ce mode s'exécute hors d'Eclipse et ne fonctionne pas.

Résultat attendu : le fichier généré est identique à `sortie_attendue_catalogue.generated.js`, aux espaces près.

### 5. Vérification de la syntaxe

```
node --check catalogue.generated.js
```

Une sortie vide indique une syntaxe JavaScript valide.

## Suivi

- [ ] Étape 1 : métamodèle généré, contraintes rattachées, modèle d'exemple valide
- [ ] Étape 2 : grammaire générée, exemple sans erreur
- [ ] Étape 3 : transformation exécutée, `catalogue_app.xmi` conforme
- [ ] Étape 4 : `catalogue.generated.js` produit et conforme à la sortie attendue
- [ ] Étape 5 : syntaxe JavaScript vérifiée

## Notes

- Les identifiants sont nommés `name` dans le métamodèle, car Xtext résout les références croisées par cet attribut.
- Les contenus linguistiques (mots, vidéos, licences) sont fictifs et marqués `NON_VALIDE` : aucun signe n'a été validé par une personne sourde ou un interprète.
- Le template `main` est annoté `[comment @main /]`, ce qu'Acceleo exige pour lancer la génération.

## Références

- Cours *Ingénierie des Modèles*, EPD-HSE-5081, chapitres 3 à 7.
- Documentation officielle d'EMF, Xtext, ATL, Acceleo et OCL (Eclipse Modeling Project).

## Auteur

F, Génie logiciel, niveau 5.
