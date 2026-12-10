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
public class GooseFinderAppTest {

    @Before
    public void setUp() {
        // Launch the main activity before each test
        ActivityScenario.launch(MainActivity.class);
    }

    @Test
    public void app_launchesSuccessfully() {
        // Check that the main activity displays the correct title
        onView(withId(R.id.titleText))
                .check(matches(withText("Goose Finder 9000")));
        
        // Check that the start button is displayed
        onView(withId(R.id.startButton))
                .check(matches(ViewMatchers.isDisplayed()));
    }
}
