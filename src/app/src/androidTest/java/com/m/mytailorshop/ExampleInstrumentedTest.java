package com.m.mytailorshop;

import android.content.Context;
import android.support.test.InstrumentationRegistry;
import android.support.test.runner.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * Instrumented MeasurementTypeAdb, which will execute on an Android device.
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {
    @Test
    public void useAppContext() throws Exception {
        // Context of the app under MeasurementTypeAdb.
        Context appContext = InstrumentationRegistry.getTargetContext();

        assertEquals("com.m.mytailorshop", appContext.getPackageName());
    }
}
