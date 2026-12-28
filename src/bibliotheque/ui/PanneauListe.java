package bibliotheque.ui;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/** Écran générique : recherche, tableau triable et boutons d'action. */
abstract class PanneauListe<T> extends JPanel {
    protected final FenetrePrincipale fenetre;
    private final List<T> elements = new ArrayList<>();
    private final DefaultTableModel modele;
    private final JTable table;
    private final TableRowSorter<DefaultTableModel> trieur;
    private final JTextField recherche = new JTextField(25);
    protected final JPanel barre = new JPanel(new FlowLayout(FlowLayout.LEFT));

    PanneauListe(FenetrePrincipale fenetre, String... colonnes) {
        super(new BorderLayout(8, 8));
        this.fenetre = fenetre;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        modele = new DefaultTableModel(colonnes, 0) {
            @Override public boolean isCellEditable(int l, int c) { return false; }
        };
        table = new JTable(modele);
        table.setRowHeight(26);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        trieur = new TableRowSorter<>(modele);
        table.setRowSorter(trieur);
        recherche.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { filtrer(); }
            @Override public void removeUpdate(DocumentEvent e) { filtrer(); }
            @Override public void changedUpdate(DocumentEvent e) { filtrer(); }
        });
        JPanel haut = new JPanel(new FlowLayout(FlowLayout.LEFT));
        haut.add(new JLabel("Rechercher :"));
        haut.add(recherche);
        add(haut, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(barre, BorderLayout.SOUTH);
    }

    private void filtrer() {
        trieur.setRowFilter(RowFilter.regexFilter("(?iu)" + Pattern.quote(recherche.getText().trim())));
    }

    protected void bouton(String texte, Runnable action) {
        JButton b = new JButton(texte);
        b.addActionListener(e -> fenetre.executer(action));
        barre.add(b);
    }

    protected T selection() {
        int ligne = table.getSelectedRow();
        if (ligne < 0) throw new bibliotheque.metier.RegleException("Sélectionnez d'abord une ligne.");
        return elements.get(table.convertRowIndexToModel(ligne));
    }

    protected abstract Iterable<T> source();
    protected abstract Object[] ligne(T element);

    void rafraichir() {
        elements.clear();
        modele.setRowCount(0);
        for (T t : source()) {
            elements.add(t);
            modele.addRow(ligne(t));
        }
    }
}
