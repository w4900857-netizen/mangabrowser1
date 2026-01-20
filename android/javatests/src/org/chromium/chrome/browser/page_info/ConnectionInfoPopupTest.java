// Copyright 2017 The Chromium Authors. All rights reserved.
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.

package com.manga.browser.browser.page_info;

import android.support.test.filters.MediumTest;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.chromium.base.ThreadUtils;
import org.chromium.base.test.util.CommandLineFlags;
import org.chromium.base.test.util.Feature;
import org.chromium.base.test.util.RetryOnFailure;
import com.manga.browser.browser.ChromeActivity;
import com.manga.browser.browser.ChromeSwitches;
import com.manga.browser.test.ChromeActivityTestRule;
import com.manga.browser.test.ChromeJUnit4ClassRunner;

/**
 * Tests for ConnectionInfoPopup.
 */
@RunWith(ChromeJUnit4ClassRunner.class)
@CommandLineFlags.Add({ChromeSwitches.DISABLE_FIRST_RUN_EXPERIENCE})
public class ConnectionInfoPopupTest {
    @Rule
    public ChromeActivityTestRule<ChromeActivity> mActivityTestRule =
            new ChromeActivityTestRule<>(ChromeActivity.class);

    /**
     * Tests that ConnectionInfoPopup can be instantiated and shown.
     */
    @Test
    @MediumTest
    @Feature({"ConnectionInfoPopup"})
    @RetryOnFailure
    public void testShow() throws InterruptedException {
        mActivityTestRule.startMainActivityOnBlankPage();
        ThreadUtils.runOnUiThreadBlocking(new Runnable() {
            @Override
            public void run() {
                ConnectionInfoPopup.show(
                        mActivityTestRule.getActivity(), mActivityTestRule.getWebContents());
            }
        });
    }
}
