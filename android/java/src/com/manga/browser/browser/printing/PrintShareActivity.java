// Copyright 2016 The Chromium Authors. All rights reserved.
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.

package com.manga.browser.browser.printing;

import com.manga.browser.R;
import com.manga.browser.browser.ChromeActivity;
import com.manga.browser.browser.preferences.PrefServiceBridge;
import com.manga.browser.browser.share.ShareActivity;
import com.manga.browser.browser.tab.Tab;
import org.chromium.printing.PrintingController;
import org.chromium.printing.PrintingControllerImpl;

/**
 * A simple activity that allows Chrome to expose print as an option in the share menu.
 */
public class PrintShareActivity extends ShareActivity {
    @Override
    protected void handleShareAction(ChromeActivity triggeringActivity) {
        triggeringActivity.onMenuOrKeyboardAction(R.id.print_id, true);
    }

    public static boolean featureIsAvailable(Tab currentTab) {
        PrintingController printingController = PrintingControllerImpl.getInstance();
        return (printingController != null && !currentTab.isNativePage()
                && !currentTab.isShowingInterstitialPage() && !printingController.isBusy()
                && PrefServiceBridge.getInstance().isPrintingEnabled());
    }
}
