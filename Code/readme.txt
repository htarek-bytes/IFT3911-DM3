IFT3911 - DM3 - Partie de Tarek

Contenu : Fabrique abstraite, Singleton des fabriques, Commande avec annulation,
Facade SystemeReservation, et entites necessaires a leur execution.
Les patrons et cas d'utilisation de Martial restent a integrer.

Prerequis : JDK 11 ou plus recent, avec javac et java accessibles.
Aucune bibliotheque externe. Pas de base de donnees ni de GUI.

Depuis le dossier Code, sous PowerShell :
  $sourcesDM3 = (Get-ChildItem -LiteralPath src -Recurse -Filter '*.java').FullName
  javac -parameters -encoding UTF-8 -d bin $sourcesDM3
  java -cp bin reservation.application.Demo

Sous Linux ou macOS, depuis Code :
  find src -name '*.java' > sources.txt
  javac -parameters -encoding UTF-8 -d bin @sources.txt
  java -cp bin reservation.application.Demo

Le programme cree trois vols, trois trajets et trois itineraires par defaut,
puis montre une affectation de tarif et son annulation.
Les donnees initiales sont dans Demo.donneesInitiales().
Les donnees restent en memoire pendant une execution.

API principale :
  SystemeReservation.fabrique(mode) : mode = avion, train ou bateau
  creer(entite), modifier(entite), supprimer(id)
  affecterPrix(idVoyage, classe, montant), annuler()
  consulter(), trouver(id), consulterPrix(idVoyage, classe)

Les trois fabriques creent les lieux, transporteurs et voyages de leur famille.
Le parametre escales contient les points dans l'ordre, depart et arrivee inclus.
Utiliser la facade pour les mutations afin de conserver un historique commun.

Le projet Visual Paradigm a ouvrir est :
  ../Design/projet-DM3-Tarek.vpp
Les diagrammes DM3 correspondent au code fourni. Les diagrammes DM2 reference
sont conserves pour comparaison. Le rapport donne les hypotheses et limites.
