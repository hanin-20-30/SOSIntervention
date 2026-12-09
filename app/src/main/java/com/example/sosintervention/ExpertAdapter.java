package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    // القائمة الكاملة لجميع الخبراء
    private final ArrayList<Expert> toutes;

    // لون النص الافتراضي لسعر الساعة
    private static final int COULEUR_TARIF_DEFAUT = 0xFF333333;
    // لون الخلفية الرمادي الفاتح
    private static final int COULEUR_GRIS_CLAIR = 0xFFE0E0E0;

    public ExpertAdapter(Context context, ArrayList<Expert> toutes) {
        // نمرر نسخة من القائمة للمحوّل حتى نتمكن من تصفيتها
        super(context, 0, new ArrayList<>(toutes));
        this.toutes = toutes;
    }

    // دالة التصفية: تحدّث المحوّل الموجود دون إنشاء نسخة جديدة
    public void filtrer(boolean seulementDisponibles) {
        // مسح العناصر الحالية
        clear();
        // إضافة العناصر المناسبة فقط
        for (Expert e : toutes) {
            if (!seulementDisponibles || e.isEstDisponible()) {
                add(e);
            }
        }
        // إعلام القائمة بتغير البيانات
        notifyDataSetChanged();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // إعادة استخدام العرض إن وُجد وإلا إنشاء عرض جديد
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // جلب الخبير الموجود في هذا الموضع
        Expert e = getItem(position);

        ImageView icone = convertView.findViewById(R.id.imgIcone);
        TextView nom = convertView.findViewById(R.id.txtNom);
        TextView specialite = convertView.findViewById(R.id.txtSpecialite);
        TextView tarif = convertView.findViewById(R.id.txtTarif);
        View pastille = convertView.findViewById(R.id.viewDispo);

        // تعبئة البيانات
        icone.setImageResource(e.getIconeResId());
        nom.setText(e.getNom());
        specialite.setText(e.getSpecialite());
        tarif.setText(((int) e.getTarifHoraire() == e.getTarifHoraire()
                ? String.valueOf((int) e.getTarifHoraire())
                : String.valueOf(e.getTarifHoraire())) + " DT/h");

        // الدائرة الخضراء إذا كان متاحا وإلا الحمراء
        pastille.setBackgroundResource(e.isEstDisponible()
                ? R.drawable.pastille_verte : R.drawable.pastille_rouge);

        // القاعدة: غير متاح و السعر أكبر تماما من 50 => خلفية رمادية والسعر أحمر مشطوب
        boolean grise = !e.isEstDisponible() && e.getTarifHoraire() > 50;
        if (grise) {
            convertView.setBackgroundColor(COULEUR_GRIS_CLAIR);
            tarif.setTextColor(Color.RED);
            tarif.setPaintFlags(tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // إعادة النمط الافتراضي (ضروري بسبب إعادة استخدام العروض)
            convertView.setBackgroundColor(Color.TRANSPARENT);
            tarif.setTextColor(COULEUR_TARIF_DEFAUT);
            tarif.setPaintFlags(tarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}
