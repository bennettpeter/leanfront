package org.mythtv.leanfront.ui;

import androidx.fragment.app.Fragment;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.leanback.app.BackgroundManager;
import androidx.leanback.app.BrowseSupportFragment;
import androidx.leanback.widget.ArrayObjectAdapter;
import androidx.leanback.widget.ListRowPresenter;
import androidx.leanback.widget.PageRow;
import androidx.leanback.widget.Row;

import org.mythtv.leanfront.R;
import org.mythtv.leanfront.model.MyHeaderItem;
import org.mythtv.leanfront.model.Settings;

public class ManageRecordingsFragment extends BrowseSupportFragment {

    private static final int HEADER_ID_GUIDE = 1;
    private static final int HEADER_ID_RECRULES = 2;
    private static final int HEADER_ID_UPCOMING = 3;
    private static final int HEADER_ID_NEWTITLES = 4;

    private ArrayObjectAdapter mRowsAdapter;
    private boolean isGuide;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        Intent intent = requireActivity().getIntent();
        String type = String.valueOf(intent.getCharSequenceExtra("TYPE"));
        isGuide = "GUIDE".equals(type);
        super.onCreate(savedInstanceState);
        setupUi();
        loadData();
        BackgroundManager backgroundManager = BackgroundManager.getInstance(requireActivity());
        backgroundManager.attach(requireActivity().getWindow());
        getMainFragmentRegistry().registerFragment(PageRow.class,
                new PageRowFragmentFactory(backgroundManager));

    }

    @Override
    public void onResume() {
        super.onResume();
        if (isGuide) {
            setHeadersState(HEADERS_DISABLED);
        }
    }

    private void setupUi() {
        setHeadersState(HEADERS_ENABLED);
        setHeadersTransitionOnBackEnabled(true);
        setBrandColor(Color.parseColor(Settings.getString("pref_color_card_dflt")));

        // Set search icon color.
        setSearchAffordanceColor(Color.parseColor(Settings.getString("pref_color_search_bn")));

        if (isGuide)
            setTitle(getString(R.string.title_program_guide));
        else
            setTitle(getString(R.string.title_manage_recordings));
        setOnSearchClickedListener(view -> {
            Intent intent = new Intent(requireActivity(), SearchActivity.class);
            startActivity(intent);
        });

        prepareEntranceTransition();
    }

    private void loadData() {
        mRowsAdapter = new ArrayObjectAdapter(new ListRowPresenter());
        setAdapter(mRowsAdapter);
        createRows();
        startEntranceTransition();
    }

    private void createRows() {
        if (!isGuide) {
            MyHeaderItem headerItem3 = new MyHeaderItem(HEADER_ID_UPCOMING, getString(R.string.title_upcoming));
            PageRow pageRow3 = new PageRow(headerItem3);
            mRowsAdapter.add(pageRow3);
            MyHeaderItem headerItem2 = new MyHeaderItem(HEADER_ID_RECRULES, getString(R.string.title_rec_rules));
            PageRow pageRow2 = new PageRow(headerItem2);
            mRowsAdapter.add(pageRow2);
        }
        MyHeaderItem headerItem1 = new MyHeaderItem(HEADER_ID_GUIDE, getString(R.string.title_program_guide));
        PageRow pageRow1 = new PageRow(headerItem1);
        mRowsAdapter.add(pageRow1);
        if (isGuide)
            setHeadersState(HEADERS_HIDDEN);
        if (!isGuide) {
            MyHeaderItem headerItem4 = new MyHeaderItem(HEADER_ID_NEWTITLES, getString(R.string.new_title_search));
            PageRow pageRow4 = new PageRow(headerItem4);
            mRowsAdapter.add(pageRow4);
        }
    }

    public void pageDown(int direction) {
        int selectedRowNum = getSelectedPosition();
        if (isGuide)
            selectedRowNum = 0;
        if (selectedRowNum < 0)
            return;
        if (isShowingHeaders())
            return;
        PageRow row = (PageRow)mRowsAdapter.get(selectedRowNum);
        if (row != null) {
            MyHeaderItem header = (MyHeaderItem) row.getHeaderItem();
            Paging gfrag = (Paging) header.getFragment();
            gfrag.pageDown(direction);
        }
    }

    private static class PageRowFragmentFactory extends BrowseSupportFragment.FragmentFactory<Fragment> {
        private final BackgroundManager mBackgroundManager;

        PageRowFragmentFactory(BackgroundManager backgroundManager) {
            this.mBackgroundManager = backgroundManager;
        }

        @Override
        public Fragment createFragment(Object rowObj) {
            Row row = (Row)rowObj;
            MyHeaderItem header = (MyHeaderItem)row.getHeaderItem();
            mBackgroundManager.setDrawable(null);
            Fragment frag;
            switch ((int)header.getId()) {
                case HEADER_ID_GUIDE:
                    frag = new GuideFragment();
                    break;
                case HEADER_ID_RECRULES:
                    frag =  new RecRulesFragment();
                    break;
                case HEADER_ID_UPCOMING:
                    frag = new UpcomingFragment();
                    break;
                case HEADER_ID_NEWTITLES:
                    frag = new SearchFragment();
                    ((SearchFragment)frag).type = SearchFragment.TYPE_NEWTITLES;
                    break;
                default:
                    return null;
            }
            header.setFragment(frag);
            return frag;
        }
    }

    interface Paging {
        void pageDown(int direction);
    }
}
