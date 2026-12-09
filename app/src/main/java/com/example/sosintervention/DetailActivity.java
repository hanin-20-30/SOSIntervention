package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    private static final String SIGNATURE = "Chiraz et Hanin";

    // بيانات الخبير المستلمة
    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;
    private boolean dispo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // استرجاع البيانات المرسلة من MainActivity
        Intent in = getIntent();
        nom = in.getStringExtra(MainActivity.AB_EXPERT_NOM);
        specialite = in.getStringExtra(MainActivity.AB_EXPERT_SPECIALITE);
        telephone = in.getStringExtra(MainActivity.AB_EXPERT_TELEPHONE);
        email = in.getStringExtra(MainActivity.AB_EXPERT_EMAIL);
        tarif = in.getDoubleExtra(MainActivity.AB_EXPERT_TARIF, 0);
        latitude = in.getDoubleExtra(MainActivity.AB_EXPERT_LATITUDE, 0);
        longitude = in.getDoubleExtra(MainActivity.AB_EXPERT_LONGITUDE, 0);
        dispo = in.getBooleanExtra(MainActivity.AB_EXPERT_DISPO, false);
        int icone = in.getIntExtra(MainActivity.AB_EXPERT_ICONE, 0);
        int position = in.getIntExtra(MainActivity.AB_EXPERT_POSITION, 0);
        int total = in.getIntExtra(MainActivity.AB_EXPERT_TOTAL, 0);

        // عرض البيانات في الواجهة
        ((ImageView) findViewById(R.id.imgIconeDetail)).setImageResource(icone);
        ((TextView) findViewById(R.id.txtRang)).setText("Intervenant n°" + (position + 1) + " sur " + total);
        ((TextView) findViewById(R.id.txtNomDetail)).setText(nom);
        ((TextView) findViewById(R.id.txtSpecialiteDetail)).setText(specialite);
        ((TextView) findViewById(R.id.txtTarifDetail)).setText("Tarif : " + tarif + " DT/h");
        ((TextView) findViewById(R.id.txtTelDetail)).setText("Téléphone : " + telephone);
        ((TextView) findViewById(R.id.txtEmailDetail)).setText("Email : " + email);
        ((TextView) findViewById(R.id.txtCoordDetail)).setText("GPS : " + latitude + ", " + longitude);
        ((TextView) findViewById(R.id.txtDispoDetail)).setText(dispo ? "Disponible" : "Indisponible");

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // زر الاتصال: يفتح تطبيق الهاتف مع الرقم
        btnAppeler.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
            lancer(intent, "Aucune application d'appel disponible.");
        });

        // زر تحديد الموقع: يفتح تطبيق الخرائط على الإحداثيات
        btnLocaliser.setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:" + latitude + "," + longitude
                    + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            lancer(intent, "Aucune application de cartographie disponible.");
        });

        // زر طلب عرض سعر: يفتح تطبيق البريد مع المستلم والموضوع والنص
        btnDevis.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
            // النص ينتهي بالتوقيع (الاسم واللقب الكاملين)
            intent.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour " + nom + ",\n\n"
                    + "Je souhaite obtenir un devis pour une intervention en tant que "
                    + specialite + ".\n\n"
                    + "Cordialement,\n" + SIGNATURE);
            lancer(intent, "Aucune application de messagerie disponible.");
        });
    }

    // دالة مساعدة: تتحقق من وجود تطبيق متوافق قبل startActivity
    private void lancer(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // لا يوجد تطبيق مناسب: عرض رسالة Toast
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}
