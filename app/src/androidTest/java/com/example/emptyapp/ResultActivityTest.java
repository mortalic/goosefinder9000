package com.example.emptyapp;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class ResultActivityTest {

    @Before
    public void setUp() {
        // Launch the activity before each test
        ActivityScenario.launch(ResultActivity.class);
    }

    @Test
    public void resultActivity_RendersCorrectly() {
        // Check that the confidence text is displayed
        onView(withId(R.id.confidenceTextView))
                .check(matches(withText("Goose probability: 0%")));
    }
}
