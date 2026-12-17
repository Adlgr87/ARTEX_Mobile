package com.honer.artexmobile;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class NavigationSmokeTest {

    @After
    public void stopEngine() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        EngineService.INSTANCE.stop(context);
    }

    @Test
    public void allSixScreensMountWithoutCrash() throws Exception {
        Class<?>[] expected = {
            PanelScreen.class,
            EngineScreen.class,
            TerminalScreen.class,
            FindingsScreen.class,
            GraphScreen.class,
            SettingsScreen.class
        };

        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            scenario.onActivity(activity -> {
                for (int i = 0; i < expected.length; i++) {
                    activity.goTo(i);
                    View screen = readScreen(activity);
                    assertNotNull("screen " + i + " is null", screen);
                    assertTrue(
                        "screen " + i + " expected " + expected[i].getSimpleName()
                            + " but was " + screen.getClass().getSimpleName(),
                        expected[i].isInstance(screen)
                    );
                }
            });
        }
    }

    @Test
    public void findingsEmptyStateNavigatesToMotor() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            scenario.onActivity(activity -> {
                activity.goTo(3);
                View screen = readScreen(activity);
                TextView action = findTextView(screen, "Crear una tarea");
                assertNotNull("falta la acción del estado vacío", action);
                action.performClick();
                assertTrue(readScreen(activity) instanceof EngineScreen);
            });
        }
    }

    @Test
    public void settingsRefreshReflectsChangedSetting() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            scenario.onActivity(activity -> {
                activity.goTo(5);
                SettingsScreen screen = (SettingsScreen) readScreen(activity);
                Db.INSTANCE.setSetting("budget_turns", "77");
                screen.refresh();
                android.widget.EditText turns = findEditTextByHint(screen, "Turnos por tarea (40)");
                assertNotNull("no se reconstruyó Ajustes", turns);
                assertEquals("77", turns.getText().toString());
                Db.INSTANCE.setSetting("budget_turns", "40");
                screen.refresh();
            });
        }
    }

    @Test
    public void databaseHasCoreTables() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        SQLiteDatabase db = context.openOrCreateDatabase("artex.db", Context.MODE_PRIVATE, null);
        Set<String> tables = new HashSet<>();
        try (Cursor cursor = db.rawQuery(
            "SELECT name FROM sqlite_master WHERE type='table' ORDER BY name", null
        )) {
            while (cursor.moveToNext()) {
                tables.add(cursor.getString(0));
            }
        } finally {
            db.close();
        }

        assertTrue(tables.containsAll(Arrays.asList(
            "tasks", "intents", "evidence", "findings", "assets", "facts",
            "activity", "llm", "settings"
        )));
    }

    private static TextView findTextView(View root, String text) {
        if (root instanceof TextView && text.contentEquals(((TextView) root).getText())) {
            return (TextView) root;
        }
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                TextView found = findTextView(group.getChildAt(i), text);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private static EditText findEditTextByHint(View root, String hint) {
        if (root instanceof EditText && hint.contentEquals(((EditText) root).getHint())) {
            return (EditText) root;
        }
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                EditText found = findEditTextByHint(group.getChildAt(i), hint);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private static View readScreen(MainActivity activity) {
        try {
            Field field = MainActivity.class.getDeclaredField("screen");
            field.setAccessible(true);
            return (View) field.get(activity);
        } catch (ReflectiveOperationException e) {
            throw new AssertionError("No se pudo leer la pantalla actual", e);
        }
    }
}
