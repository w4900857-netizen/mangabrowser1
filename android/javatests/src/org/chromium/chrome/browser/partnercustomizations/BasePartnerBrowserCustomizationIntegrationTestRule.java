// Copyright 2015 The Chromium Authors. All rights reserved.
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.

package com.manga.browser.browser.partnercustomizations;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;

import com.manga.browser.browser.ChromeActivity;
import com.manga.browser.test.ChromeActivityTestRule;
import com.manga.browser.test.partnercustomizations.TestPartnerBrowserCustomizationsProvider;

/**
 * Basic shared functionality for partner customization integration tests.
 */
public class BasePartnerBrowserCustomizationIntegrationTestRule
        extends ChromeActivityTestRule<ChromeActivity> {
    BasePartnerBrowserCustomizationIntegrationTestRule() {
        super(ChromeActivity.class);
    }

    @Override
    public Statement apply(final Statement base, Description desc) {
        return super.apply(new Statement() {
            @Override
            public void evaluate() throws Throwable {
                PartnerBrowserCustomizations.ignoreBrowserProviderSystemPackageCheckForTests(true);
                PartnerBrowserCustomizations.setProviderAuthorityForTests(
                        TestPartnerBrowserCustomizationsProvider.class.getName());
                base.evaluate();
            }
        }, desc);
    }
}
