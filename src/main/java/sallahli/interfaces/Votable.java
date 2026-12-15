package sallahli.interfaces;

import sallahli.model.Citoyen;

/** Élément pour lequel les citoyens peuvent voter (fil du quartier). */
public interface Votable {
    boolean voter(Citoyen c);

    int getNbVotes();
}
