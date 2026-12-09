package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    public static final String AB_EXPERT_NOM = "AB_EXPERT_NOM";
    public static final String AB_EXPERT_SPECIALITE = "AB_EXPERT_SPECIALITE";
    public static final String AB_EXPERT_TARIF = "AB_EXPERT_TARIF";
    public static final String AB_EXPERT_TELEPHONE = "AB_EXPERT_TELEPHONE";
    public static final String AB_EXPERT_EMAIL = "AB_EXPERT_EMAIL";
    public static final String AB_EXPERT_LATITUDE = "AB_EXPERT_LATITUDE";
    public static final String AB_EXPERT_LONGITUDE = "AB_EXPERT_LONGITUDE";
    public static final String AB_EXPERT_DISPO = "AB_EXPERT_DISPO";
    public static final String AB_EXPERT_ICONE = "AB_EXPERT_ICONE";
    public static final String AB_EXPERT_POSITION = "AB_EXPERT_POSITION";
    public static final String AB_EXPERT_TOTAL = "AB_EXPERT_TOTAL";

    // قائمة جميع الخبراء في الذاكرة
    private final ArrayList<Expert> experts = new ArrayList<>();
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // تحميل 12 خبيرا عند التشغيل
        chargerExperts();

        CheckBox chkDispo = findViewById(R.id.chkDispo);
        ListView listView = findViewById(R.id.listExperts);

        // إنشاء المحوّل مرة واحدة وربطه بالقائمة
        adapter = new ExpertAdapter(this, experts);
        listView.setAdapter(adapter);

        // عند تغيير الفلتر نحدّث المحوّل الموجود بدون إنشاء نسخة جديدة
        chkDispo.setOnCheckedChangeListener((buttonView, isChecked) -> adapter.filtrer(isChecked));

        // عند النقر على سطر نفتح DetailActivity بنية صريحة
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Expert e = adapter.getItem(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(AB_EXPERT_NOM, e.getNom());
            intent.putExtra(AB_EXPERT_SPECIALITE, e.getSpecialite());
            intent.putExtra(AB_EXPERT_TARIF, e.getTarifHoraire());
            intent.putExtra(AB_EXPERT_TELEPHONE, e.getTelephone());
            intent.putExtra(AB_EXPERT_EMAIL, e.getEmail());
            intent.putExtra(AB_EXPERT_LATITUDE, e.getLatitude());
            intent.putExtra(AB_EXPERT_LONGITUDE, e.getLongitude());
            intent.putExtra(AB_EXPERT_DISPO, e.isEstDisponible());
            intent.putExtra(AB_EXPERT_ICONE, e.getIconeResId());
            // الموضع في القائمة المعروضة (يبدأ من 0) والعدد الإجمالي المعروض
            intent.putExtra(AB_EXPERT_POSITION, position);
            intent.putExtra(AB_EXPERT_TOTAL, adapter.getCount());
            startActivity(intent);
        });
    }

    // دالة تحميل الخبراء (12 خبيرا متنوعا بين متاح وغير متاح)
    private void chargerExperts() {
        experts.add(new Expert("Ahmed Ben Ali", "Plombier", 40, "+21620111222", "ahmed.benali@sos.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        experts.add(new Expert("Sami Trabelsi", "Serrurier", 60, "+21621222333", "sami.trabelsi@sos.tn", 36.8190, 10.1658, false, R.drawable.ic_serrurier));
        experts.add(new Expert("Karim Jlassi", "Réparateur machine à café", 35, "+21622333444", "karim.jlassi@sos.tn", 36.7948, 10.1800, true, R.drawable.ic_cafe));
        experts.add(new Expert("Walid Mansouri", "Réparateur Telecom", 55, "+21623444555", "walid.mansouri@sos.tn", 36.8500, 10.2000, false, R.drawable.ic_telecom));
        experts.add(new Expert("Hichem Gharbi", "Électricien", 45, "+21624555666", "hichem.gharbi@sos.tn", 36.8320, 10.2400, true, R.drawable.ic_electricien));
        experts.add(new Expert("Nabil Hammami", "Plombier", 70, "+21625666777", "nabil.hammami@sos.tn", 36.7700, 10.2100, false, R.drawable.ic_plombier));
        experts.add(new Expert("Fares Khelifi", "Serrurier", 30, "+21626777888", "fares.khelifi@sos.tn", 36.8650, 10.1900, true, R.drawable.ic_serrurier));
        experts.add(new Expert("Mehdi Sassi", "Réparateur machine à café", 50, "+21627888999", "mehdi.sassi@sos.tn", 36.8000, 10.1500, false, R.drawable.ic_cafe));
        experts.add(new Expert("Anis Dridi", "Réparateur Telecom", 42, "+21628999000", "anis.dridi@sos.tn", 36.8400, 10.1300, true, R.drawable.ic_telecom));
        experts.add(new Expert("Slim Ouerghi", "Électricien", 65, "+21629000111", "slim.ouerghi@sos.tn", 36.8100, 10.2200, false, R.drawable.ic_electricien));
        experts.add(new Expert("Rami Chaabane", "Plombier", 38, "+21650111222", "rami.chaabane@sos.tn", 36.7900, 10.1700, true, R.drawable.ic_plombier));
        experts.add(new Expert("Oussama Bouzid", "Serrurier", 52, "+21651222333", "oussama.bouzid@sos.tn", 36.8250, 10.1950, true, R.drawable.ic_serrurier));
    }
}
