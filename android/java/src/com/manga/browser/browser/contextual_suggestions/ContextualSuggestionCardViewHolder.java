// Copyright 2018 The Chromium Authors. All rights reserved.
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.

package com.manga.browser.browser.contextual_suggestions;

import com.manga.browser.R;
import com.manga.browser.browser.ntp.ContextMenuManager;
import com.manga.browser.browser.ntp.snippets.SnippetArticleViewHolder;
import com.manga.browser.browser.offlinepages.OfflinePageBridge;
import com.manga.browser.browser.suggestions.SuggestionsBinder;
import com.manga.browser.browser.suggestions.SuggestionsRecyclerView;
import com.manga.browser.browser.suggestions.SuggestionsUiDelegate;
import com.manga.browser.browser.widget.displaystyle.UiConfig;

/** Holder for a contextual suggestions card. **/
public class ContextualSuggestionCardViewHolder extends SnippetArticleViewHolder {
    ContextualSuggestionCardViewHolder(SuggestionsRecyclerView parent,
            ContextMenuManager contextMenuManager, SuggestionsUiDelegate uiDelegate,
            UiConfig uiConfig, OfflinePageBridge offlinePageBridge) {
        super(parent, contextMenuManager, uiDelegate, uiConfig, offlinePageBridge,
                R.layout.contextual_suggestions_card_modern);
    }

    @Override
    public boolean isItemSupported(@ContextMenuManager.ContextMenuItemId int menuItemId) {
        return menuItemId != ContextMenuManager.ID_LEARN_MORE && super.isItemSupported(menuItemId);
    }

    @Override
    public boolean isDismissable() {
        return false;
    }

    @Override
    protected SuggestionsBinder createBinder(SuggestionsUiDelegate uiDelegate) {
        return new SuggestionsBinder(itemView, uiDelegate, true);
    }
}
