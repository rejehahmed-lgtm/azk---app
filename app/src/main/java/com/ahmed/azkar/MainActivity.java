package com.ahmed.azkar;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    private boolean atHome = true;
    private final int GREEN = Color.rgb(27, 94, 32);

    // كل ذكر: النص ثم عدد التكرار
    private final String[][] MORNING = {
        {"أصبحنا وأصبح الملك لله، والحمد لله", "1"},
        {"اللهم بك أصبحنا، وبك أمسينا، وبك نحيا، وبك نموت، وإليك النشور", "1"},
        {"بسم الله الذي لا يضر مع اسمه شيء في الأرض ولا في السماء وهو السميع العليم", "3"},
        {"رضيت بالله رباً، وبالإسلام ديناً، وبمحمد صلى الله عليه وسلم نبياً", "3"},
        {"سبحان الله وبحمده", "100"}
    };
    private final String[][] EVENING = {
        {"أمسينا وأمسى الملك لله، والحمد لله", "1"},
        {"اللهم بك أمسينا، وبك أصبحنا، وبك نحيا، وبك نموت، وإليك المصير", "1"},
        {"بسم الله الذي لا يضر مع اسمه شيء في الأرض ولا في السماء وهو السميع العليم", "3"},
        {"أعوذ بكلمات الله التامات من شر ما خلق", "3"},
        {"سبحان الله وبحمده", "100"}
    };
    private final String[][] PRAYER = {
        {"أستغفر الله", "3"},
        {"سبحان الله", "33"},
        {"الحمد لله", "33"},
        {"الله أكبر", "33"}
    };
    private final String[][] TASBEEH = {
        {"سبحان الله وبحمده، سبحان الله العظيم", "100"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    private LinearLayout newPage(String title) {
        ScrollView scroll = new ScrollView(this);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        page.setPadding(40, 60, 40, 60);

        TextView header = new TextView(this);
        header.setText(title);
        header.setTextSize(28);
        header.setTextColor(GREEN);
        header.setGravity(Gravity.CENTER);
        header.setPadding(0, 0, 0, 40);
        page.addView(header);

        scroll.addView(page);
        setContentView(scroll);
        return page;
    }

    private Button newButton(String text) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextSize(20);
        b.setTextColor(Color.WHITE);
        b.setBackgroundColor(GREEN);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        p.setMargins(0, 15, 0, 15);
        b.setLayoutParams(p);
        return b;
    }

    private void addSection(LinearLayout page, String name, String[][] list) {
        Button b = newButton(name);
        b.setOnClickListener(v -> showList(name, list));
        page.addView(b);
    }

    private void showHome() {
        atHome = true;
        LinearLayout page = newPage("أذكار");
        addSection(page, "أذكار الصباح", MORNING);
        addSection(page, "أذكار المساء", EVENING);
        addSection(page, "أذكار بعد الصلاة", PRAYER);
        addSection(page, "التسبيح", TASBEEH);
    }

    private void showList(String title, String[][] list) {
        atHome = false;
        LinearLayout page = newPage(title);

        for (String[] item : list) {
            TextView text = new TextView(this);
            text.setText(item[0]);
            text.setTextSize(22);
            text.setTextColor(Color.BLACK);
            text.setGravity(Gravity.CENTER);
            text.setPadding(0, 30, 0, 10);
            page.addView(text);

            final int[] left = {Integer.parseInt(item[1])};
            Button counter = newButton("المتبقي: " + left[0]);
            counter.setOnClickListener(v -> {
                left[0]--;
                if (left[0] > 0) {
                    counter.setText("المتبقي: " + left[0]);
                } else {
                    counter.setText("تم ✓");
                    counter.setEnabled(false);
                    counter.setBackgroundColor(Color.GRAY);
                }
            });
            page.addView(counter);
        }

        Button back = newButton("رجوع");
        back.setOnClickListener(v -> showHome());
        page.addView(back);
    }

    @Override
    public void onBackPressed() {
        if (atHome) super.onBackPressed();
        else showHome();
    }
}