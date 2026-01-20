// Copyright 2018 The Chromium Authors. All rights reserved.
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.

package com.manga.browser.browser.contextual_suggestions;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.OnScrollListener;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import org.chromium.base.ApiCompatibilityUtils;
import com.manga.browser.R;
import com.manga.browser.browser.contextual_suggestions.ContextualSuggestionsModel.ClusterListObservable;
import com.manga.browser.browser.modelutil.RecyclerViewModelChangeProcessor;
import com.manga.browser.browser.ntp.ContextMenuManager;
import com.manga.browser.browser.ntp.cards.NewTabPageViewHolder;
import com.manga.browser.browser.profiles.Profile;
import com.manga.browser.browser.suggestions.SuggestionsRecyclerView;
import com.manga.browser.browser.suggestions.SuggestionsUiDelegate;
import com.manga.browser.browser.widget.displaystyle.UiConfig;
import org.chromium.ui.base.WindowAndroid;

/**
 * Coordinator for the content sub-component. Responsible for communication with the parent
 * {@link ContextualSuggestionsCoordinator} and lifecycle of sub-component objects.
 */
class ContentCoordinator {
    private final SuggestionsRecyclerView mRecyclerView;

    private ContextualSuggestionsModel mModel;
    private WindowAndroid mWindowAndroid;
    private ContextMenuManager mContextMenuManager;
    private RecyclerViewModelChangeProcessor<ClusterListObservable, NewTabPageViewHolder>
            mModelChangeProcessor;

    /**
     * Construct a new {@link ContentCoordinator}.
     * @param context The {@link Context} used to retrieve resources.
     * @param parentView The parent {@link View} to which the content will eventually be attached.
     */
    ContentCoordinator(Context context, ViewGroup parentView) {
        mRecyclerView = (SuggestionsRecyclerView) LayoutInflater.from(context).inflate(
                R.layout.contextual_suggestions_layout, parentView, false);
    }

    /** @return The content {@link View}. */
    View getView() {
        return mRecyclerView;
    }

    /** @return The vertical scroll offset of the content view. */
    int getVerticalScrollOffset() {
        return mRecyclerView.computeVerticalScrollOffset();
    }

    /**
     * Show suggestions, retrieved from the model, in the content view.
     *
     * @param context The {@link Context} used to retrieve resources.
     * @param profile The regular {@link Profile}.
     * @param uiDelegate The {@link SuggestionsUiDelegate} used to help construct items in the
     *                   content view.
     * @param model The {@link ContextualSuggestionsModel} for the component.
     * @param windowAndroid The {@link WindowAndroid} for attaching a context menu listener.
     * @param closeContextMenuCallback The callback when a context menu is closed.
     */
    void showSuggestions(Context context, Profile profile, SuggestionsUiDelegate uiDelegate,
            ContextualSuggestionsModel model, WindowAndroid windowAndroid,
            Runnable closeContextMenuCallback) {
        mModel = model;
        mWindowAndroid = windowAndroid;

        mContextMenuManager = new ContextMenuManager(uiDelegate.getNavigationDelegate(),
                mRecyclerView::setTouchEnabled, closeContextMenuCallback);
        mWindowAndroid.addContextMenuCloseListener(mContextMenuManager);

        ContextualSuggestionsAdapter adapter = new ContextualSuggestionsAdapter(context, profile,
                new UiConfig(mRecyclerView), uiDelegate, mModel, mContextMenuManager);
        mRecyclerView.setAdapter(adapter);

        mModelChangeProcessor = new RecyclerViewModelChangeProcessor<>(adapter);
        mModel.mClusterListObservable.addObserver(mModelChangeProcessor);

        // TODO(twellington): Should this be a proper model property, set by the mediator and bound
        // to the RecyclerView?
        mRecyclerView.addOnScrollListener(new OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                mModel.setToolbarShadowVisibility(mRecyclerView.canScrollVertically(-1));
            }
        });

        if (mModel.isSlimPeekEnabled()) {
            ApiCompatibilityUtils.setPaddingRelative(mRecyclerView,
                    ApiCompatibilityUtils.getPaddingStart(mRecyclerView),
                    context.getResources().getDimensionPixelSize(
                            R.dimen.bottom_control_container_slim_expanded_height),
                    ApiCompatibilityUtils.getPaddingEnd(mRecyclerView),
                    mRecyclerView.getPaddingBottom());
        }
    }

    /** Destroy the content component. */
    void destroy() {
        // The model outlives the content sub-component. Remove the observer so that this object
        // can be garbage collected.
        if (mModelChangeProcessor != null) {
            mModel.mClusterListObservable.removeObserver(mModelChangeProcessor);
        }
        if (mWindowAndroid != null) {
            mWindowAndroid.removeContextMenuCloseListener(mContextMenuManager);
        }
    }
}
