package projet.fst.ma.app;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.service.EtudiantService;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EtudiantService es = new EtudiantService(this);

        // Insertion
        es.create(new Etudiant("ALAMI", "ALI"));
        es.create(new Etudiant("RAMI", "AMAL"));
        es.create(new Etudiant("SAFI", "MHMED"));
        es.create(new Etudiant("SELAOUI", "REDA"));
        es.create(new Etudiant("ALAMI", "WAFA"));

        // Affichage
        for (Etudiant e : es.findAll()) {
            Log.d("ETUDIANT", e.getId() + " - " +
                    e.getNom() + " " + e.getPrenom());
        }

        // Suppression de l'id 3
        Etudiant e = es.findById(3);

        if (e != null) {
            es.delete(e);
        }

        Log.d("DELETE", "Après suppression");

        for (Etudiant et : es.findAll()) {
            Log.d("ETUDIANT", et.getId() + " - " +
                    et.getNom() + " " + et.getPrenom());
        }
    }
}