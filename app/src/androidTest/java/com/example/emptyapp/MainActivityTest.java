package com.example.emptyapp;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class MainActivityTest {

    @Before
    public void setUp() {
        // Launch the activity before each test
        ActivityScenario.launch(MainActivity.class);
    }

    @Test
    public void mainActivity_RendersCorrectly() {
        // Check that the title text is displayed
        Espresso.onView(withId(R.id.titleText))
                .check(matches(withText("Goose Finder 9000")));
        
        // Check that the start button is displayed
        Espresso.onView(withId(R.id.startButton))
                .check(matches(ViewMatchers.isDisplayed()));
    }
}
