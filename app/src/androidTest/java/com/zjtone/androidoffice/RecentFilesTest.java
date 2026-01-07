package com.zjtone.androidoffice;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import android.net.Uri;
import androidx.test.espresso.intent.rule.IntentsTestRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.intent.Intents.intending;
import static androidx.test.espresso.intent.matcher.IntentMatchers.isInternal;
import static org.hamcrest.Matchers.not;

@RunWith(AndroidJUnit4.class)
public class RecentFilesTest {

    @Rule
    public IntentsTestRule<MainActivity> activityRule = new IntentsTestRule<>(MainActivity.class);

    @Test
    public void testRecentFiles() {
        // Create a fake intent result
        Intent resultData = new Intent();
        String filePath = "/storage/emulated/0/Download/test.txt";
        Uri fileUri = Uri.parse("file://" + filePath);
        resultData.setData(fileUri);
        Instrumentation.ActivityResult result = new Instrumentation.ActivityResult(Activity.RESULT_OK, resultData);

        // Stub the intent
        intending(not(isInternal())).respondWith(result);

        // Click the open file button
        onView(withId(R.id.button)).perform(click());

        // Check that the list view is updated
        onView(withText(filePath)).check(matches(withId(android.R.id.text1)));
    }
}
