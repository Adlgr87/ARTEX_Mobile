package com.honer.artexmobile;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import java.io.File;
import java.io.FileOutputStream;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class UiScreenshotTest {

    @Test
    public void captureSixScreens() throws Exception {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        File dir = new File(context.getExternalFilesDir(null), "screenshots");
        if (!dir.exists() && !dir.mkdirs()) {
            throw new AssertionError("No se pudo crear el directorio de capturas");
        }

        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            scenario.onActivity(activity -> {
                String[] names = {"panel", "motor", "terminal", "hallazgos", "grafo", "ajustes"};
                int width = activity.getResources().getDisplayMetrics().widthPixels;
                int height = activity.getResources().getDisplayMetrics().heightPixels;
                View decor = activity.getWindow().getDecorView();

                for (int i = 0; i < names.length; i++) {
                    activity.goTo(i);
                    decor.measure(
                        View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
                        View.MeasureSpec.makeMeasureSpec(height, View.MeasureSpec.EXACTLY)
                    );
                    decor.layout(0, 0, width, height);
                    Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    decor.draw(new Canvas(bitmap));
                    File out = new File(dir, names[i] + ".png");
                    try (FileOutputStream stream = new FileOutputStream(out)) {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
                    } catch (Exception e) {
                        throw new AssertionError("No se pudo guardar " + out, e);
                    } finally {
                        bitmap.recycle();
                    }
                }
            });
        }
    }
}
