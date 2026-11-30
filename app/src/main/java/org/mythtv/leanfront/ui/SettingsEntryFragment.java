/*
 * Copyright (c) 2019-2020 Peter Bennett
 *
 * This file is part of MythTV-leanfront.
 *
 * MythTV-leanfront is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.

 * MythTV-leanfront is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.

 * You should have received a copy of the GNU General Public License
 * along with MythTV-leanfront.  If not, see <https://www.gnu.org/licenses/>.
 */

package org.mythtv.leanfront.ui;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Environment;
import android.text.InputType;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.leanback.app.GuidedStepSupportFragment;
import androidx.leanback.widget.GuidanceStylist;
import androidx.leanback.widget.GuidedAction;

import org.mythtv.leanfront.MyApplication;
import org.mythtv.leanfront.R;
import org.mythtv.leanfront.data.BackendCache;
import org.mythtv.leanfront.data.VideoDbHelper;
import org.mythtv.leanfront.model.Settings;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SettingsEntryFragment extends GuidedStepSupportFragment {
    private static final String TAG = "lfe";
    private static final String CLASS = "SettingsEntryFragment";
    // For multiple occurrence items (e.g. playback groups),
    // add 100, 200, 300 etc. to the number
    private static final int ID_BACKEND_IP = 1;
    private static final int ID_HTTP_PORT = 2;
    private static final int ID_BOOKMARK_LOCAL = 5;
    private static final int ID_PLAYBACK = 7;
    private static final int ID_SKIP_FWD = 8;
    private static final int ID_SKIP_BACK = 9;
    private static final int ID_JUMP = 10;
    public static final int ID_PROG_LIST_OPTIONS = 11;
    private static final int ID_SEQ_ORIG_AIRDATE = 12;
    private static final int ID_SEQ_DESCENDING = 13;
    private static final int ID_BACKEND_MAC = 14;
    public static final int ID_BACKEND = 15;
    private static final int ID_AUDIO = 16;
    private static final int ID_AUDIO_AUTO = 17;
    private static final int ID_AUDIO_MEDIACODEC = 18;
    private static final int ID_AUDIO_FFMPEG = 19;
    private static final int ID_IDLE_TIMEOUT = 21;
    private static final int ID_FRAMERATE_MATCH = 22;
    private static final int ID_SUBTITLE_SIZE = 23;
    private static final int ID_ERROR_TOAST = 24;
    private static final int ID_SHOW_RECENTS = 25;
    private static final int ID_RECENTS_DELETED = 26;
    private static final int ID_RECENTS_WATCHED = 27;
    private static final int ID_RELATED_DELETED = 28;
    private static final int ID_RELATED_WATCHED = 29;
    private static final int ID_RECENTS_DAYS = 30;
    private static final int ID_RECENTS_TRIM = 32;
    private static final int ID_TWEAKS = 33;
    private static final int ID_TWEAK_SEARCH_PKTS = 34;
    private static final int ID_LIVETV_ROWSIZE = 35;
    private static final int ID_VIDEO_PARENTAL = 36;
    private static final int ID_AUDIO_PAUSE = 37;
    private static final int ID_AUTOPLAY = 38;
    private static final int ID_AUDIO_SYNC = 39;
    private static final int ID_CAPTIONS = 40;
    private static final int ID_MERGE_VIDEOS = 41;
    private static final int ID_COMMSKIP = 43;
    private static final int ID_COMMSKIP_OFF = 44;
    private static final int ID_COMMSKIP_NOTIFY = 45;
    private static final int ID_COMMSKIP_SKIP = 46;
    private static final int ID_COMMSKIP_START = 47;
    private static final int ID_COMMSKIP_END = 48;
    private static final int ID_UPDOWN = 49;
    private static final int ID_UPDOWN_CONTROLS = 50;
    private static final int ID_UPDOWN_JUMP = 51;
    private static final int ID_UPDOWN_SKIPCOM = 52;
    private static final int ID_LEFTRIGHT = 53;
    private static final int ID_LEFTRIGHT_REWFF = 54;
    private static final int ID_LEFTRIGHT_JUMP = 55;
    private static final int ID_LEFTRIGHT_SKIPCOM = 56;
    private static final int ID_REWFF = 57;
    private static final int ID_REWFF_REWFF = 58;
    private static final int ID_REWFF_JUMP = 59;
    private static final int ID_REWFF_SKIPCOM = 60;
    private static final int ID_SPEED = 61;
    private static final int ID_MAX_VIDS = 62;
    private static final int ID_REFRESH_MINS = 63;
    private static final int ID_BACKEND_USERID = 64;
    private static final int ID_BACKEND_PASSWD = 65;
    private static final int ID_HTTP_SSL = 66;
    private static final int ID_POSS_EMPTY = 67;
    private static final int ID_VIDEO = 68;
    private static final int ID_VIDEO_AUTO = 69;
    private static final int ID_VIDEO_MEDIACODEC = 70;
    private static final int ID_VIDEO_FFMPEG = 71;
    private static final int ID_NUM_CC_CHANS = 72;
    private static final int ID_FILTER = 73;
    private static final int ID_FILTER_RECGRP = 74;
    private static final int ID_FILTER_CATEGORY = 75;
    private static final int ID_FILTER_NONE = 76;
    private static final int ID_VOLUME = 77;
    private static final int ID_HIDE_WATCHED = 78;
    private static final int ID_GUIDE_TIMESLOTS = 79;
    private static final int ID_GUIDE_OPTIONS = 80;
    private static final int ID_COLOR_OPTIONS = 81;
    private static final int ID_COLOR_BG = 82;
    private static final int ID_COLOR_CARD_DFLT = 83;
    private static final int ID_COLOR_CARD_SEL = 84;
    private static final int ID_COLOR_SEARCH_BN = 85;
    private static final int ID_SHARE_RECENTS = 86;
    private static final int ID_COLOR_LETTERBOX = 87;
    private static final int ID_SEQ_MULTI_ORIG_AIRDATE = 88;
    private static final int ID_SEQ_MULTI_DESCENDING = 89;

    private static final String KEY_EXPAND = "EXPAND";

    private static final int ACTION_BACKUP_DB = 1;
    private static final int ACTION_BACKUP_SETTINGS = 2;
    private static final int ACTION_RESTORE_DB = 3;
    private static final int ACTION_RESTORE_SETTINGS = 4;

    private GuidedAction mBackendAction;
    private GuidedAction mAudioAction;
    private GuidedAction mVideoAction;
    private GuidedAction mCommskipAction;

    private String mPriorBackend;
    private String mPriorHttpPort;
    private String mPriorRowsize;
    private String mPriorParental;
    private String mPriorFilter;
    private ArrayList<String> mPlayGroupList;
    public static boolean isActive = false;
    private boolean canClose = true;
    private boolean mustRestart = false;


    @NonNull
    @Override
    public GuidanceStylist onCreateGuidanceStylist() {
        /* enabled by default */
        OnBackPressedCallback bpCallback = new OnBackPressedCallback(true /* enabled by default */) {
            @Override
            public void handleOnBackPressed() {
                if (canClose) {
                    setEnabled(false);
                    requireActivity().getOnBackPressedDispatcher().onBackPressed();
                } else
                    canClose = true;
            }
        };
        if (android.os.Build.VERSION.SDK_INT >= 36)
            requireActivity().getOnBackPressedDispatcher().addCallback(this, bpCallback);

        //noinspection CommentedOutCode
        return new GuidanceStylist() {
            // This is commented because save to external directories is no longer
            // permitted
//            @Override
//            public int onProvideLayoutId() {
//                return R.layout.settings_guidance;
//            }
        };
    }

    @NonNull
    @Override
    public GuidanceStylist.Guidance onCreateGuidance(Bundle savedInstanceState) {
        String title = getString(R.string.personal_settings);
        String breadcrumb = "";
        String description = getString(R.string.pref_title_settings);
        Drawable icon = ContextCompat.getDrawable(requireContext(), R.drawable.ic_settings);
        return new GuidanceStylist.Guidance(title, description, breadcrumb, icon);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putStringArrayList("playgroups",mPlayGroupList);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        if (savedInstanceState != null)
            mPlayGroupList = savedInstanceState.getStringArrayList("playgroups");
        else
            mPlayGroupList = ( (SettingsActivity)requireActivity() ).getPlayGroupList();  // ACTION_GETPLAYGROUPLIST
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onCreateActions(@NonNull List<GuidedAction> actions, Bundle savedInstanceState) {

        String str = Settings.getString("pref_backend");
        List<GuidedAction> subActions = new ArrayList<>();
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_BACKEND_IP)
                .title(R.string.pref_title_backend_ip)
                .description(str)
                .descriptionEditable(true)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_HTTP_PORT)
                .title(R.string.pref_title_http_port)
                .description(Settings.getString("pref_http_port"))
                .descriptionEditable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
        str = Settings.getString("pref_backend_userid");
        if (BackendCache.getInstance().loginNeeded && !str.equals
                (MyApplication.singleton.firebaseRemoteConfig.getString("demo_user"))) {
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_BACKEND_USERID)
                    .title(R.string.pref_title_backend_userid)
                    .description(str)
                    .descriptionEditable(true)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_BACKEND_PASSWD)
                    .title(R.string.pref_title_backend_passwd)
                    .description(Settings.getString("pref_backend_passwd"))
                    .descriptionEditable(true)
                    // Specifyng a password field turns off speech recgnition
                    .descriptionEditInputType(InputType.TYPE_TEXT_VARIATION_PASSWORD)
                    .build());
        }
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_BACKEND_MAC)
                .title(R.string.pref_title_backend_mac)
                .description(Settings.getString("pref_backend_mac"))
                .descriptionEditable(true)
                .build());
        actions.add(mBackendAction = new GuidedAction.Builder(getActivity())
                .id(ID_BACKEND)
                .title(R.string.pref_title_backend)
                .description(backendDesc())
                .subActions(subActions)
                .build());

        // playback entries one per playback group
        for (int ix = 0 ; ix < mPlayGroupList.size(); ix++)
            //noinspection CommentedOutCode
        {
            int addon = 100 * ix;
            String group = mPlayGroupList.get(ix);
            subActions = new ArrayList<>();
            str = Settings.getString("pref_framerate_match", group);
            GuidedAction.Builder tmp = new GuidedAction.Builder(getActivity());
            tmp.id(ID_FRAMERATE_MATCH + addon)
                    .title(R.string.pref_title_framerate_match)
                    .checked("true".equals(str))
                    .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID);
//            if (Build.VERSION.SDK_INT < 23)
//                tmp.description(R.string.pref_msg_needs_6_0)
//                        .enabled(false);
            subActions.add(tmp.build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_SKIP_FWD + addon)
                    .title(R.string.pref_title_skip_fwd)
                    .description(Settings.getString("pref_skip_fwd", group))
                    .descriptionEditable(true)
                    .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_SKIP_BACK + addon)
                    .title(R.string.pref_title_skip_back)
                    .description(Settings.getString("pref_skip_back", group))
                    .descriptionEditable(true)
                    .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_JUMP + addon)
                    .title(R.string.pref_title_jump)
                    .description(Settings.getString("pref_jump", group))
                    .descriptionEditable(true)
                    .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                    .build());

            str = Settings.getString("pref_updown", group);
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_UPDOWN_CONTROLS + addon)
                    .title(R.string.pref_updown_controls)
                    .checked("controls".equals(str))
                    .description(R.string.pref_arrows)
                    .checkSetId(ID_UPDOWN + addon)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_UPDOWN_JUMP + addon)
                    .title(R.string.pref_updown_jump)
                    .checked("jump".equals(str))
                    .description(R.string.pref_arrows)
                    .checkSetId(ID_UPDOWN + addon)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_UPDOWN_SKIPCOM + addon)
                    .title(R.string.pref_updown_skipcom)
                    .checked("skipcom".equals(str))
                    .description(R.string.pref_arrows)
                    .checkSetId(ID_UPDOWN + addon)
                    .build());

            str = Settings.getString("pref_leftright", group);
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_LEFTRIGHT_REWFF + addon)
                    .title(R.string.pref_leftright_rewff)
                    .checked("rewff".equals(str))
                    .description(R.string.pref_arrows)
                    .checkSetId(ID_LEFTRIGHT + addon)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_LEFTRIGHT_JUMP + addon)
                    .title(R.string.pref_leftright_jump)
                    .checked("jump".equals(str))
                    .description(R.string.pref_arrows)
                    .checkSetId(ID_LEFTRIGHT + addon)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_LEFTRIGHT_SKIPCOM + addon)
                    .title(R.string.pref_leftright_skipcom)
                    .checked("skipcom".equals(str))
                    .description(R.string.pref_arrows)
                    .checkSetId(ID_LEFTRIGHT + addon)
                    .build());

            str = Settings.getString("pref_rewff", group);
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_REWFF_REWFF + addon)
                    .title(R.string.pref_rewff_rewff)
                    .checked("rewff".equals(str))
                    .description(R.string.pref_rewff)
                    .checkSetId(ID_REWFF + addon)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_REWFF_JUMP + addon)
                    .title(R.string.pref_rewff_jump)
                    .checked("jump".equals(str))
                    .description(R.string.pref_rewff)
                    .checkSetId(ID_REWFF + addon)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_REWFF_SKIPCOM + addon)
                    .title(R.string.pref_rewff_skipcom)
                    .checked("skipcom".equals(str))
                    .description(R.string.pref_rewff)
                    .checkSetId(ID_REWFF + addon)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_SUBTITLE_SIZE + addon)
                    .title(R.string.pref_title_subtitle_size)
                    .description(Settings.getString("pref_subtitle_size", group))
                    .descriptionEditable(true)
                    .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_COLOR_LETTERBOX + addon)
                    .title(R.string.pref_color_letterbox)
                    .description(Settings.getString("pref_color_letterbox", group))
                    .descriptionEditable(true)
                    .descriptionEditInputType(InputType.TYPE_CLASS_TEXT)
                    .build());
            str = Settings.getString("pref_autoplay", group);
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_AUTOPLAY + addon)
                    .title(R.string.pref_autoplay)
                    .checked("true".equals(str))
                    .description(R.string.pref_autoplay_desc)
                    .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_CAPTIONS + addon)
                    .title(R.string.pref_captions)
                    .description(Settings.getString("pref_captions", group))
                    .descriptionEditable(true)
                    .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_AUDIO_SYNC + addon)
                    .title(R.string.pref_audio_sync)
                    .description(Settings.getString("pref_audio_sync", group))
                    .descriptionEditable(true)
                    // Fire Stick ignores the SIGNED part and allows only positive numbers.
//                    .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER
//                            | InputType.TYPE_NUMBER_FLAG_SIGNED)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_SPEED + addon)
                    .title(R.string.pref_speed)
                    .description(Settings.getString("pref_speed", group))
                    .descriptionEditable(true)
                    .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                    .build());
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_VOLUME + addon)
                    .title(R.string.pref_volume)
                    .description(Settings.getString("pref_volume", group))
                    .descriptionEditable(true)
                    .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                    .build());
            str = Settings.getString("pref_poss_empty", group);
            subActions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_POSS_EMPTY + addon)
                    .title(R.string.pref_poss_empty)
                    .checked("true".equals(str))
                    .description(R.string.pref_poss_empty_desc)
                    .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                    .build());

            str = requireContext().getString(R.string.pref_title_playback,group);
            actions.add(new GuidedAction.Builder(getActivity())
                    .id(ID_PLAYBACK + addon)
                    .title(str)
                    .subActions(subActions)
                    .build());
        }

        // Commercial Skip
        subActions = new ArrayList<>();
        // 0=off, 1=notify, 2=skip
        int commskip = Settings.getInt("pref_commskip");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COMMSKIP_OFF)
                .title(R.string.menu_commskip_off)
                .checked(commskip == 0)
                .description(R.string.pref_commskip_off_desc)
                .checkSetId(ID_COMMSKIP)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COMMSKIP_NOTIFY)
                .title(R.string.menu_commskip_notify)
                .checked(commskip == 1)
                .description(R.string.pref_commskip_notify_desc)
                .checkSetId(ID_COMMSKIP)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COMMSKIP_SKIP)
                .title(R.string.menu_commskip_skip)
                .checked(commskip == 2)
                .description(R.string.pref_commskip_skip_desc)
                .checkSetId(ID_COMMSKIP)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .title(R.string.pref_commskip_adj_title)
                .description(R.string.pref_commskip_adj_desc)
                .infoOnly(true)
                .multilineDescription(true)
                .build());
        // This should be signed number but fire stick does not support that
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COMMSKIP_START)
                .title(R.string.pref_commskip_start)
                .description(Settings.getString("pref_commskip_start"))
                .descriptionEditable(true)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COMMSKIP_END)
                .title(R.string.pref_commskip_end)
                .description(Settings.getString("pref_commskip_end"))
                .descriptionEditable(true)
                .build());
        actions.add(mCommskipAction = new GuidedAction.Builder(getActivity())
                .id(ID_COMMSKIP)
                .title(R.string.title_commskip)
                .description(commskipdesc())
                .subActions(subActions)
                .build());

        // Program List Options
        subActions = new ArrayList<>();
        str = Settings.getString("pref_seq");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_SEQ_ORIG_AIRDATE)
                .title(R.string.pref_seq_orig_airdate)
                .checked("airdate".equals(str))
                .description(R.string.pref_seq_orig_airdate_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_seq_ascdesc");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_SEQ_DESCENDING)
                .title(R.string.pref_seq_descending)
                .checked("desc".equals(str))
                .description(R.string.pref_seq_descending_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_seq_multi");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_SEQ_MULTI_ORIG_AIRDATE)
                .title(R.string.pref_seq_multi_orig_airdate)
                .checked("airdate".equals(str))
                .description(R.string.pref_seq_multi_orig_airdate_desc)
                .multilineDescription(true)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_seq_multi_ascdesc");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_SEQ_MULTI_DESCENDING)
                .title(R.string.pref_seq_multi_descending)
                .checked("desc".equals(str))
                .description(R.string.pref_seq_descending_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_hide_watched");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_HIDE_WATCHED)
                .title(R.string.pref_hide_watched)
                .checked("true".equals(str))
                .description(R.string.pref_hide_watched_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_merge_videos");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_MERGE_VIDEOS)
                .title(R.string.pref_merge_videos)
                .checked("true".equals(str))
                .description(R.string.pref_merge_videos_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        String recents = Settings.getString("pref_show_recents");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_SHOW_RECENTS)
                .title(R.string.pref_show_recents)
                .checked("true".equals(recents))
                .description(R.string.pref_show_recents_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_RECENTS_DAYS)
                .title(R.string.pref_recents_days)
                .description(Settings.getString("pref_recents_days"))
                .descriptionEditable("true".equals(recents))
                .enabled("true".equals(recents))
                .focusable("true".equals(recents))
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
        String shareRecents = Settings.getString("pref_share_recents");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_SHARE_RECENTS)
                .title(R.string.pref_share_recents)
                .description(R.string.pref_share_recents_desc)
                .checked("true".equals(shareRecents))
                .enabled("true".equals(recents))
                .focusable("true".equals(recents))
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        String recentsDel = Settings.getString("pref_recents_deleted");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_RECENTS_DELETED)
                .title(R.string.pref_recents_deleted)
                .description(R.string.pref_recents_deleted_desc)
                .checked("true".equals(recentsDel))
                .enabled("true".equals(recents))
                .focusable("true".equals(recents))
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        String recentsWatched = Settings.getString("pref_recents_watched");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_RECENTS_WATCHED)
                .title(R.string.pref_recents_watched)
                .description(R.string.pref_recents_watched_desc)
                .checked("true".equals(recentsWatched))
                .enabled("true".equals(recents))
                .focusable("true".equals(recents))
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_recents_trim");
        boolean recentsTrimmable = "true".equals(recents)
                && ("true".equals(recentsDel) || "true".equals(recentsWatched));
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_RECENTS_TRIM)
                .title(R.string.pref_recents_trim)
                .description(R.string.pref_recents_trim_desc)
                .checked("true".equals(str))
                .enabled(recentsTrimmable)
                .focusable(recentsTrimmable)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_related_deleted");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_RELATED_DELETED)
                .title(R.string.pref_related_deleted)
                .checked("true".equals(str))
                .description(R.string.pref_related_deleted_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_related_watched");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_RELATED_WATCHED)
                .title(R.string.pref_related_watched)
                .checked("true".equals(str))
                .description(R.string.pref_related_watched_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_filter");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_FILTER_RECGRP)
                .title(R.string.pref_filter_recgrp)
                .checked("recgrp".equals(str))
                .description(R.string.pref_filter_recgrp_desc)
                .checkSetId(ID_FILTER)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_FILTER_CATEGORY)
                .title(R.string.pref_filter_category)
                .checked("category".equals(str))
                .description(R.string.pref_filter_category_desc)
                .checkSetId(ID_FILTER)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_FILTER_NONE)
                .title(R.string.pref_filter_none)
                .checked("none".equals(str))
                .description(R.string.pref_filter_none_desc)
                .checkSetId(ID_FILTER)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_LIVETV_ROWSIZE)
                .title(R.string.pref_livetv_rowsize)
                .description(Settings.getString("pref_livetv_rowsize"))
                .descriptionEditable(true)
                .enabled(true)
                .focusable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_VIDEO_PARENTAL)
                .title(R.string.pref_video_parental)
                .description(Settings.getString("pref_video_parental"))
                .descriptionEditable(true)
                .enabled(true)
                .focusable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
        actions.add(new GuidedAction.Builder(getActivity())
                .id(ID_PROG_LIST_OPTIONS)
                .title(R.string.pref_title_lists)
                .subActions(subActions)
                .build());

        // Colors
        subActions = new ArrayList<>();
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COLOR_BG)
                .title(R.string.pref_color_bg)
                .description(Settings.getString("pref_color_bg"))
                .descriptionEditable(true)
                .enabled(true)
                .focusable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_TEXT)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COLOR_CARD_DFLT)
                .title(R.string.pref_color_card_dflt)
                .description(Settings.getString("pref_color_card_dflt"))
                .descriptionEditable(true)
                .enabled(true)
                .focusable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_TEXT)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COLOR_CARD_SEL)
                .title(R.string.pref_color_card_sel)
                .description(Settings.getString("pref_color_card_sel"))
                .descriptionEditable(true)
                .enabled(true)
                .focusable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_TEXT)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COLOR_SEARCH_BN)
                .title(R.string.pref_color_search_bn)
                .description(Settings.getString("pref_color_search_bn"))
                .descriptionEditable(true)
                .enabled(true)
                .focusable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_TEXT)
                .build());
        actions.add(new GuidedAction.Builder(getActivity())
                .id(ID_COLOR_OPTIONS)
                .title(R.string.pref_color_options)
                        .description(R.string.pref_color_options_desc)
                .subActions(subActions)
                .build());

        // Program Guide Options
        subActions = new ArrayList<>();
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_GUIDE_TIMESLOTS)
                .title(R.string.pref_guide_timeslots)
                .description(Settings.getString("pref_guide_timeslots"))
                .descriptionEditable(true)
                .enabled(true)
                .focusable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
        actions.add(new GuidedAction.Builder(getActivity())
                .id(ID_GUIDE_OPTIONS)
                .title(R.string.pref_title_guide)
                .subActions(subActions)
                .build());

        subActions = new ArrayList<>();
        str = Settings.getString("pref_audio");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_AUDIO_AUTO)
                .title(R.string.pref_decode_auto)
                .checked("auto".equals(str))
                .description(R.string.pref_audio_auto_desc)
                .checkSetId(ID_AUDIO)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_AUDIO_MEDIACODEC)
                .title(R.string.pref_decode_mediacodec)
                .checked("mediacodec".equals(str))
                .description(R.string.pref_audio_mediacodec_desc)
                .checkSetId(ID_AUDIO)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_AUDIO_FFMPEG)
                .title(R.string.pref_decode_ffmpeg)
                .checked("ffmpeg".equals(str))
                .description(R.string.pref_audio_ffmpeg_desc)
                .checkSetId(ID_AUDIO)
                .build());
        actions.add(mAudioAction = new GuidedAction.Builder(getActivity())
                .id(ID_AUDIO)
                .title(R.string.pref_ff_title)
                .description(audiodesc())
                .subActions(subActions)
                .build());

        subActions = new ArrayList<>();
        str = Settings.getString("pref_video");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_VIDEO_AUTO)
                .title(R.string.pref_decode_auto)
                .checked("auto".equals(str))
                .description(R.string.pref_audio_auto_desc)
                .checkSetId(ID_VIDEO)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_VIDEO_MEDIACODEC)
                .title(R.string.pref_decode_mediacodec)
                .checked("mediacodec".equals(str))
                .description(R.string.pref_video_mediacodec_desc)
                .checkSetId(ID_VIDEO)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_VIDEO_FFMPEG)
                .title(R.string.pref_decode_ffmpeg)
                .checked("ffmpeg".equals(str))
                .description(R.string.pref_video_ffmpeg_desc)
                .checkSetId(ID_VIDEO)
                .build());
        actions.add(mVideoAction = new GuidedAction.Builder(getActivity())
                .id(ID_VIDEO)
                .title(R.string.pref_ff_video_title)
                .description(videodesc())
                .subActions(subActions)
                .build());

        subActions = new ArrayList<>();

        // Advanced
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_TWEAK_SEARCH_PKTS)
                .title(R.string.pref_tweak_ts_search_pkts)
                .description(Settings.getString("pref_tweak_ts_search_pkts"))
                .descriptionEditable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_IDLE_TIMEOUT)
                .title(R.string.pref_title_idle_timeout)
                .description(Settings.getString("pref_idle_timeout"))
                .descriptionEditable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
        // This is actually last play pos but stored as pref_bookmark
        // for backward compatibility
        str = Settings.getString("pref_bookmark");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_BOOKMARK_LOCAL)
                .title(R.string.pref_bookmark_local)
                .checked("local".equals(str))
                .description(R.string.pref_bookmark_mythtv)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_error_toast");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_ERROR_TOAST)
                .title(R.string.pref_error_toast)
                .checked("true".equals(str))
                .description(R.string.pref_error_toast_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_audio_pause");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_AUDIO_PAUSE)
                .title(R.string.pref_audio_pause)
                .checked("true".equals(str))
                .description(R.string.pref_audio_pause_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        str = Settings.getString("pref_http_ssl");
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_HTTP_SSL)
                .title(R.string.pref_title_http_ssl)
                .checked("true".equals(str))
                .description(R.string.pref_title_http_ssl_desc)
                .checkSetId(GuidedAction.CHECKBOX_CHECK_SET_ID)
                .build());
        actions.add(new GuidedAction.Builder(getActivity())
                .id(ID_TWEAKS)
                .title(R.string.pref_tweaks_title)
                .subActions(subActions)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_MAX_VIDS)
                .title(R.string.pref_max_vids)
                .description(Settings.getString("pref_max_vids"))
                .descriptionEditable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_REFRESH_MINS)
                .title(R.string.pref_refresh_mins)
                .description(Settings.getString("pref_refresh_mins"))
                .descriptionEditable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
        subActions.add(new GuidedAction.Builder(getActivity())
                .id(ID_NUM_CC_CHANS)
                .title(R.string.pref_num_cc_chans)
                .description(Settings.getString("pref_num_cc_chans"))
                .descriptionEditable(true)
                .descriptionEditInputType(InputType.TYPE_CLASS_NUMBER)
                .build());
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View ret =  super.onCreateView(inflater, container, savedInstanceState);
        int expandId = requireActivity().getIntent()
                .getIntExtra(KEY_EXPAND, 0);
        GuidedAction action = findActionById(expandId);
        if (action != null) {
            expandAction(action, false);
            canClose = false;
        }
        return ret;
    }

    private String backendDesc() {
        return Settings.getString("pref_backend");
    }

    private String audiodesc() {
        return Settings.getString("pref_audio");
    }
    private String videodesc() {
        return Settings.getString("pref_video");
    }

    private String commskipdesc() {
        int ix = Settings.getInt("pref_commskip");
        Resources res = getResources();
        String[] values = res.getStringArray(R.array.menu_commskip);
        if (ix >= 0 && ix < values.length)
            return values[ix];
        else return "";
    }


    @Override
    public void onGuidedActionClicked(@NonNull GuidedAction action) {
        canClose = false;
        super.onGuidedActionClicked(action);
    }

    @Override
    public long onGuidedActionEditedAndProceed(GuidedAction action) {
        SharedPreferences.Editor editor = Settings.getEditor();
        int id = (int) action.getId();
        int actualId = id % 100;
        int groupId = id / 100;
        String group = mPlayGroupList.get(groupId);
        String newVal = String.valueOf(action.getDescription()).trim();
        BackendCache bCache = BackendCache.getInstance();
        switch(actualId) {
            case ID_BACKEND_IP:
                // strip any '[' or ']' characters, which are invalid and will
                // be used for identifying an IPV6
                newVal = newVal.replace("[","");
                newVal = newVal.replace("]","");
                Settings.putString(editor, "pref_backend",newVal);
                action.setDescription(newVal);
                mBackendAction.setDescription(newVal);
                notifyActionChanged(findActionPositionById(ID_BACKEND));
                bCache.authorization = null;
                bCache.loginNeeded = false;
                BackendCache.flush();
                break;
            case ID_HTTP_PORT:
                Settings.putString(editor, "pref_http_port",
                    validateNumber(action, 1, 65535, "pref_http_port"));
                bCache.authorization = null;
                bCache.loginNeeded = false;
                break;
            case ID_BACKEND_USERID:
                Settings.putString(editor, "pref_backend_userid",newVal);
                action.setDescription(newVal);
                bCache.authorization = null;
                bCache.loginNeeded = false;
                break;
            case ID_BACKEND_PASSWD:
                Settings.putString(editor, "pref_backend_passwd",newVal);
                action.setDescription(newVal);
                bCache.authorization = null;
                bCache.loginNeeded = false;
                break;
            case ID_BACKEND_MAC:
                Settings.putString(editor, "pref_backend_mac",newVal);
                break;
            case ID_SKIP_FWD:
                Settings.putString(editor, "pref_skip_fwd",group,
                        validateNumber(action, 1, 3600, "pref_skip_fwd"));
                break;
            case ID_SKIP_BACK:
                Settings.putString(editor, "pref_skip_back",group,
                        validateNumber(action, 1, 3600, "pref_skip_back"));
                break;
            case ID_JUMP:
                Settings.putString(editor, "pref_jump",group,
                        validateNumber(action, 1, 60, "pref_jump"));
                break;
            case ID_IDLE_TIMEOUT:
                Settings.putString(editor, "pref_idle_timeout",
                        validateNumber(action, 0, 720, "pref_idle_timeout"));
                break;
            case ID_SUBTITLE_SIZE:
                Settings.putString(editor, "pref_subtitle_size",group,
                        validateNumber(action, 25, 300, "pref_subtitle_size"));
                break;
            case ID_RECENTS_DAYS:
                Settings.putString(editor, "pref_recents_days",
                        validateNumber(action, 1, 60, "pref_recents_days"));
                break;
            case ID_TWEAK_SEARCH_PKTS:
                Settings.putString(editor, "pref_tweak_ts_search_pkts",
                        validateNumber(action, 600, 100000, "pref_tweak_ts_search_pkts"));
                break;
            case ID_LIVETV_ROWSIZE:
                Settings.putString(editor, "pref_livetv_rowsize",
                        validateNumber(action, 1, 100, "pref_livetv_rowsize"));
                break;
            case ID_VIDEO_PARENTAL:
                Settings.putString(editor, "pref_video_parental",
                        validateNumber(action, 1, 4, "pref_video_parental"));
                break;
            case ID_GUIDE_TIMESLOTS:
                Settings.putString(editor, "pref_guide_timeslots",
                        validateNumber(action, 1, 16, "pref_guide_timeslots"));
                break;
            case ID_AUDIO_SYNC:
                Settings.putString(editor, "pref_audio_sync",group,
                        validateNumber(action, -2500, 2500, "pref_audio_sync"));
                break;
            case ID_COMMSKIP_START:
                Settings.putString(editor, "pref_commskip_start",
                        validateNumber(action, -10, 10, "pref_commskip_start"));
                break;
            case ID_COMMSKIP_END:
                Settings.putString(editor, "pref_commskip_end",
                        validateNumber(action, -10, 10, "pref_commskip_end"));
                break;
            case ID_COLOR_LETTERBOX:
                Settings.putString(editor, "pref_color_letterbox",group,
                        validateColor(action, "pref_color_letterbox"));
                break;
            case ID_CAPTIONS:
                Settings.putString(editor, "pref_captions",group,
                        validateNumber(action, 0, 10, "pref_captions"));
                break;
            case ID_SPEED:
                Settings.putString(editor, "pref_speed",group,
                        validateNumber(action, 10, 800, "pref_speed"));
                break;
            case ID_VOLUME:
                Settings.putString(editor, "pref_volume",group,
                        validateNumber(action, 10, 1000, "pref_volume"));
                break;
            case ID_MAX_VIDS:
                Settings.putString(editor, "pref_max_vids",
                        validateNumber(action, 1000, 90000, "pref_max_vids"));
                break;
            case ID_REFRESH_MINS:
                // Must be divisible by 4;
                newVal = validateNumber(action, 4, 60, "pref_refresh_mins");
                int i = Integer.parseInt(newVal);
                i = (i/4)*4;
                newVal = String.valueOf(i);
                action.setDescription(newVal);
                Settings.putString(editor, "pref_refresh_mins", newVal);
                break;
            case ID_NUM_CC_CHANS:
                Settings.putString(editor, "pref_num_cc_chans",
                        validateNumber(action, 0, 4, "pref_num_cc_chans"));
                break;
            case ID_COLOR_BG:
                Settings.putString(editor, "pref_color_bg",
                        validateColor(action, "pref_color_bg"));
                mustRestart = true;
                break;
            case ID_COLOR_CARD_DFLT:
                Settings.putString(editor, "pref_color_card_dflt",
                        validateColor(action, "pref_color_card_dflt"));
                mustRestart = true;
                break;
            case ID_COLOR_CARD_SEL:
                Settings.putString(editor, "pref_color_card_sel",
                        validateColor(action, "pref_color_card_sel"));
                break;
            case ID_COLOR_SEARCH_BN:
                Settings.putString(editor, "pref_color_search_bn",
                        validateColor(action, "pref_color_search_bn"));
                mustRestart = true;
                break;
            default:
                return GuidedAction.ACTION_ID_CURRENT;
        }
        editor.commit();
        return GuidedAction.ACTION_ID_CURRENT;
    }

    private String validateNumberI(GuidedAction action, int min, int max, int defValue) {
        int i;
        String s = String.valueOf(action.getDescription()).trim();
        String org = s;
        try {
            i = Integer.parseInt(s);
        } catch (Exception e) {
            i = defValue;
        }
        if (i < min)
            i = min;
        else if (i > max)
            i = max;
        s = String.valueOf(i);
        Context context = getContext();
        if (!s.equals(org) && !org.isEmpty() && context != null) {
            String msg = context.getString(R.string.msg_invalid_num, org, s, action.getTitle());
            new AlertDialog.Builder(context, R.style.Theme_AppCompat_Dialog_Alert)
                    .setMessage(msg)
                    .show();
        }
        action.setDescription(s);
        return s;
    }

    private String validateNumber(GuidedAction action, int min, int max, String key) {
        int defValue = Settings.getDefaultInt(key);
        return validateNumberI(action, min, max, defValue);
    }

    private String validateColorD(GuidedAction action, String defValue) {
        String s = String.valueOf(action.getDescription()).trim();
        if (s.isEmpty())
            s = defValue;
        else {
            try {
                Color.parseColor(s);
            } catch (Exception e) {
                Context context = getContext();
                if (context != null) {
                    String msg = getContext().getString(R.string.msg_invalid_color, s, defValue, action.getTitle());
                    new AlertDialog.Builder(getContext(), R.style.Theme_AppCompat_Dialog_Alert)
                            .setMessage(msg)
                            .show();
                }
                s = defValue;
            }
        }
        action.setDescription(s);
        return s;
    }

    private String validateColor(GuidedAction action, String key) {
        String defValue = Settings.getDefaultString(key);
        return validateColorD(action, defValue);
    }


    @Override
    public void onGuidedActionEditCanceled(GuidedAction action) {
        int id = (int) action.getId();
        int actualId = id % 100;
        int groupId = id / 100;
        String group = mPlayGroupList.get(groupId);
        switch(actualId) {
            case ID_BACKEND_IP:
                action.setDescription(Settings.getString("pref_backend"));
                break;
            case ID_BACKEND_USERID:
                action.setDescription(Settings.getString("pref_backend_userid"));
                break;
            case ID_BACKEND_PASSWD:
                action.setDescription(Settings.getString("pref_backend_passwd"));
                break;
            case ID_BACKEND_MAC:
                action.setDescription(Settings.getString("pref_backend_mac"));
                break;
            case ID_HTTP_PORT:
                action.setDescription(Settings.getString("pref_http_port"));
                break;
            case ID_SKIP_FWD:
                action.setDescription(Settings.getString("pref_skip_fwd",group));
                break;
            case ID_SKIP_BACK:
                action.setDescription(Settings.getString("pref_skip_back",group));
                break;
            case ID_JUMP:
                action.setDescription(Settings.getString("pref_jump",group));
                break;
            case ID_IDLE_TIMEOUT:
                action.setDescription(Settings.getString("pref_idle_timeout"));
                break;
            case ID_SUBTITLE_SIZE:
                action.setDescription(Settings.getString("pref_subtitle_size",group));
                break;
            case ID_RECENTS_DAYS:
                action.setDescription(Settings.getString("pref_recents_days"));
                break;
            case ID_TWEAK_SEARCH_PKTS:
                action.setDescription(Settings.getString("pref_tweak_ts_search_pkts"));
                break;
            case ID_LIVETV_ROWSIZE:
                action.setDescription(Settings.getString("pref_livetv_rowsize"));
                break;
            case ID_VIDEO_PARENTAL:
                action.setDescription(Settings.getString("pref_video_parental"));
                break;
            case ID_GUIDE_TIMESLOTS:
                action.setDescription(Settings.getString("pref_guidde_timeslots"));
                break;
            case ID_AUDIO_SYNC:
                action.setDescription(Settings.getString("pref_audio_sync"));
                break;
            case ID_COMMSKIP_START:
                action.setDescription(Settings.getString("pref_commskip_start"));
                break;
            case ID_COMMSKIP_END:
                action.setDescription(Settings.getString("pref_commskip_end"));
                break;
            case ID_COLOR_LETTERBOX:
                action.setDescription(Settings.getString("pref_color_letterbox"));
                break;
            case ID_CAPTIONS:
                action.setDescription(Settings.getString("pref_captions"));
                break;
            case ID_SPEED:
                action.setDescription(Settings.getString("pref_speed"));
                break;
            case ID_VOLUME:
                action.setDescription(Settings.getString("pref_volume"));
                break;
            case ID_MAX_VIDS:
                action.setDescription(Settings.getString("pref_max_vids"));
                break;
            case ID_REFRESH_MINS:
                action.setDescription(Settings.getString("pref_refresh_mins"));
                break;
            case ID_NUM_CC_CHANS:
                action.setDescription(Settings.getString("pref_num_cc_chans"));
                break;
            case ID_COLOR_BG:
                action.setDescription(Settings.getString("pref_color_bg"));
                break;
            case ID_COLOR_CARD_DFLT:
                action.setDescription(Settings.getString("pref_color_bg"));
                break;
            case ID_COLOR_CARD_SEL:
                action.setDescription(Settings.getString("pref_color_bg"));
                break;

        }
    }

    @Override
    public boolean onSubGuidedActionClicked(GuidedAction action) {
        SharedPreferences.Editor editor = Settings.getEditor();
        int id = (int) action.getId();
        int actualId = id % 100;
        int groupId = id / 100;
        String group = mPlayGroupList.get(groupId);
        switch(actualId) {
            case ID_HTTP_SSL:
                if (action.isChecked())
                    Settings.putString(editor, "pref_http_ssl", "true");
                else
                    Settings.putString(editor, "pref_http_ssl", "false");
                break;
            case ID_BOOKMARK_LOCAL:
                if (action.isChecked())
                    Settings.putString(editor, "pref_bookmark", "local");
                else
                    Settings.putString(editor, "pref_bookmark", "mythtv");
                break;
            case ID_FRAMERATE_MATCH:
                if (action.isChecked())
                    Settings.putString(editor, "pref_framerate_match",group,"true");
                else
                    Settings.putString(editor, "pref_framerate_match",group,"false");
                break;
            case ID_UPDOWN_CONTROLS:
                if (action.isChecked())
                    Settings.putString(editor, "pref_updown", group, "controls");
                break;
            case ID_UPDOWN_JUMP:
                if (action.isChecked())
                    Settings.putString(editor, "pref_updown", group, "jump");
                break;
            case ID_UPDOWN_SKIPCOM:
                if (action.isChecked())
                    Settings.putString(editor, "pref_updown", group, "skipcom");
                break;
            case ID_LEFTRIGHT_REWFF:
                if (action.isChecked())
                    Settings.putString(editor, "pref_leftright", group, "rewff");
                break;
            case ID_LEFTRIGHT_JUMP:
                if (action.isChecked())
                    Settings.putString(editor, "pref_leftright", group, "jump");
                break;
            case ID_LEFTRIGHT_SKIPCOM:
                if (action.isChecked())
                    Settings.putString(editor, "pref_leftright", group,"skipcom");
                break;
            case ID_REWFF_REWFF:
                if (action.isChecked())
                    Settings.putString(editor, "pref_rewff", group,"rewff");
                break;
            case ID_REWFF_JUMP:
                if (action.isChecked())
                    Settings.putString(editor, "pref_rewff", group,"jump");
                break;
            case ID_REWFF_SKIPCOM:
                if (action.isChecked())
                    Settings.putString(editor, "pref_rewff", group,"skipcom");
                break;
            case ID_SEQ_ORIG_AIRDATE:
                if (action.isChecked())
                    Settings.putString(editor, "pref_seq", "airdate");
                else
                    Settings.putString(editor, "pref_seq", "rectime");
                break;
            case ID_SEQ_DESCENDING:
                if (action.isChecked())
                    Settings.putString(editor, "pref_seq_ascdesc", "desc");
                else
                    Settings.putString(editor, "pref_seq_ascdesc", "asc");
                break;
            case ID_SEQ_MULTI_ORIG_AIRDATE:
                if (action.isChecked())
                    Settings.putString(editor, "pref_seq_multi", "airdate");
                else
                    Settings.putString(editor, "pref_seq_multi", "rectime");
                break;
            case ID_SEQ_MULTI_DESCENDING:
                if (action.isChecked())
                    Settings.putString(editor, "pref_seq_multi_ascdesc", "desc");
                else
                    Settings.putString(editor, "pref_seq_multi_ascdesc", "asc");
                break;
            case ID_MERGE_VIDEOS:
                if (action.isChecked())
                    Settings.putString(editor, "pref_merge_videos", "true");
                else
                    Settings.putString(editor, "pref_merge_videos", "false");
                break;
            case ID_HIDE_WATCHED:
                if (action.isChecked())
                    Settings.putString(editor, "pref_hide_watched", "true");
                else
                    Settings.putString(editor, "pref_hide_watched", "false");
                break;
            case ID_SHOW_RECENTS:
                if (action.isChecked())
                    Settings.putString(editor, "pref_show_recents", "true");
                else
                    Settings.putString(editor, "pref_show_recents", "false");
                restart(ID_PROG_LIST_OPTIONS);
                break;
            case ID_SHARE_RECENTS:
                if (action.isChecked())
                    Settings.putString(editor, "pref_share_recents", "true");
                else
                    Settings.putString(editor, "pref_share_recents", "false");
                mustRestart = true;
                break;
            case ID_RECENTS_DELETED:
                if (action.isChecked())
                    Settings.putString(editor, "pref_recents_deleted", "true");
                else
                    Settings.putString(editor, "pref_recents_deleted", "false");
                if (! "true".equals(Settings.getString("pref_recents_watched")))
                    restart(ID_PROG_LIST_OPTIONS);
                break;
            case ID_RECENTS_WATCHED:
                if (action.isChecked())
                    Settings.putString(editor, "pref_recents_watched", "true");
                else
                    Settings.putString(editor, "pref_recents_watched", "false");
                if (! "true".equals(Settings.getString("pref_recents_deleted")))
                    restart(ID_PROG_LIST_OPTIONS);
                break;
            case ID_RECENTS_TRIM:
                if (action.isChecked())
                    Settings.putString(editor, "pref_recents_trim", "true");
                else
                    Settings.putString(editor, "pref_recents_trim", "false");
                break;
            case ID_RELATED_DELETED:
                if (action.isChecked())
                    Settings.putString(editor, "pref_related_deleted", "true");
                else
                    Settings.putString(editor, "pref_related_deleted", "false");
                break;
            case ID_RELATED_WATCHED:
                if (action.isChecked())
                    Settings.putString(editor, "pref_related_watched", "true");
                else
                    Settings.putString(editor, "pref_related_watched", "false");
                break;
            case ID_AUDIO_AUTO:
                if (action.isChecked())
                    Settings.putString(editor, "pref_audio", "auto");
                break;
            case ID_AUDIO_MEDIACODEC:
                if (action.isChecked())
                    Settings.putString(editor, "pref_audio", "mediacodec");
                break;
            case ID_AUDIO_FFMPEG:
                if (action.isChecked())
                    Settings.putString(editor, "pref_audio", "ffmpeg");
                break;
            case ID_VIDEO_AUTO:
                if (action.isChecked())
                    Settings.putString(editor, "pref_video", "auto");
                break;
            case ID_VIDEO_MEDIACODEC:
                if (action.isChecked())
                    Settings.putString(editor, "pref_video", "mediacodec");
                break;
            case ID_VIDEO_FFMPEG:
                if (action.isChecked())
                    Settings.putString(editor, "pref_video", "ffmpeg");
                break;
            case ID_ERROR_TOAST:
                if (action.isChecked())
                    Settings.putString(editor, "pref_error_toast", "true");
                else
                    Settings.putString(editor, "pref_error_toast", "false");
                break;
            case ID_AUDIO_PAUSE:
                if (action.isChecked())
                    Settings.putString(editor, "pref_audio_pause", "true");
                else
                    Settings.putString(editor, "pref_audio_pause", "false");
                break;
            case ID_AUTOPLAY:
                if (action.isChecked())
                    Settings.putString(editor, "pref_autoplay", group, "true");
                else
                    Settings.putString(editor, "pref_autoplay", group, "false");
                break;
            case ID_POSS_EMPTY:
                if (action.isChecked())
                    Settings.putString(editor, "pref_poss_empty", group, "true");
                else
                    Settings.putString(editor, "pref_poss_empty", group, "false");
                break;
            case ID_COMMSKIP_OFF:
                if (action.isChecked())
                    Settings.putString(editor, "pref_commskip", "0");
                break;
            case ID_COMMSKIP_NOTIFY:
                if (action.isChecked())
                    Settings.putString(editor, "pref_commskip", "1");
                break;
            case ID_COMMSKIP_SKIP:
                if (action.isChecked())
                    Settings.putString(editor, "pref_commskip", "2");
                break;
            case ID_FILTER_RECGRP:
                if (action.isChecked())
                    Settings.putString(editor, "pref_filter", "recgrp");
                break;
            case ID_FILTER_CATEGORY:
                if (action.isChecked())
                    Settings.putString(editor, "pref_filter", "category");
                break;
            case ID_FILTER_NONE:
                if (action.isChecked())
                    Settings.putString(editor, "pref_filter", "none");
                break;

            default:
                return false;
        }
        editor.commit();
        notifyActionChanged(findActionPositionById(ID_PLAYBACK));
        mAudioAction.setDescription(audiodesc());
        notifyActionChanged(findActionPositionById(ID_AUDIO));
        mVideoAction.setDescription(videodesc());
        notifyActionChanged(findActionPositionById(ID_VIDEO));
        mCommskipAction.setDescription(commskipdesc());
        notifyActionChanged(findActionPositionById(ID_COMMSKIP));
        return false;
    }

    public void onClickMenu(View ignoredView) {
        final int [] promptIds = {
                R.string.menu_backup_settings,
                R.string.menu_backup_database,
                R.string.menu_restore_settings,
                R.string.menu_restore_database
        };
        final int [] actions = {
                ACTION_BACKUP_SETTINGS, ACTION_BACKUP_DB, ACTION_RESTORE_SETTINGS, ACTION_RESTORE_DB
        };
        final String sBkupName = "leanfront_settings.xml";
        final String dbBkupName = "leanfront.db";
        // /storage/emulated/0
        File extStoreDir = Environment.getExternalStorageDirectory();
        // /data/user/0/org.mythtv.leanfront/cache
        File cacheDir = requireContext().getCacheDir();
        // /data/user/0/org.mythtv.leanfront
        File appDir = cacheDir.getParentFile();
        // /storage/emulated/0/leanfront
        File bkupDir = new File(extStoreDir + "/" +Environment.DIRECTORY_DOCUMENTS);
        File settings = new File(appDir + "/shared_prefs/org.mythtv.leanfront_preferences.xml");
        File settingsBkup = new File(bkupDir + "/" + sBkupName);
        File dbPath = requireContext().getDatabasePath("leanback");
        // /data/user/0/org.mythtv.leanfront/databases/leanback
        File db = new File(dbPath + ".db");
        File dbBkup = new File(bkupDir + "/" + dbBkupName);

        String [] prompts = new String[promptIds.length];
        for (int ix = 0 ; ix < promptIds.length; ix++)
            prompts[ix] = requireContext().getString(promptIds[ix], ix%2 == 0 ? sBkupName : dbBkupName);
        String title = requireContext().getString(R.string.backup_menu, bkupDir);
        AlertDialog.Builder alert = new AlertDialog.Builder(requireActivity(),
                R.style.Theme_AppCompat_Dialog_Alert);
        alert
                .setTitle(title)
                .setItems(prompts,
                        (dialog, which) -> {
                            String result;
                            String fName = "";
                            final boolean isRestore = actions[which] == ACTION_RESTORE_SETTINGS || actions[which] == ACTION_RESTORE_DB;
                            // The 'which' argument contains the index position
                            // of the selected item
                            switch (actions[which]) {
                                case ACTION_BACKUP_SETTINGS:
                                    fName = settingsBkup.toString();
                                    result = copyFile(settings,settingsBkup);
                                    break;
                                case ACTION_BACKUP_DB:
                                    fName = dbBkup.toString();
                                    result = lockDatabase();
                                    if (result==null) {
                                        result = copyFile(db, dbBkup);
                                        VideoDbHelper.unlockDatabase();
                                    }
                                    break;
                                case ACTION_RESTORE_SETTINGS:
                                    result = copyFile(settingsBkup,settings);
                                    break;
                                case ACTION_RESTORE_DB:
                                    result = lockDatabase();
                                    if (result==null) {
                                        result = copyFile(dbBkup, db);
                                        VideoDbHelper.unlockDatabase();
                                    }
                                    break;
                                default:
                                    result = null;
                            }
                            AlertDialog.Builder alert2 = new AlertDialog.Builder(requireActivity(),
                                    R.style.Theme_AppCompat_Dialog_Alert)
                                    .setTitle(prompts[which]);
                            if (result == null) {
                                String msg = requireContext()
                                        .getString(R.string.msg_success);
                                if (isRestore)
                                    msg = msg +  "\n" + requireContext()
                                            .getString(R.string.msg_restart);
                                else
                                    msg = msg + "\n" + fName;

                                alert2.setMessage(msg);
                            }
                            else
                                alert2.setMessage(result);
                            final String fResult = result;
                            alert2.setOnDismissListener(
                                    dialog2 -> {
                                        if (isRestore && fResult == null)
                                            restartApp();
                                    });
                            alert2.show();
                        });
        alert.show();
    }

    private void restartApp() {
        Context context = requireContext();
        Intent intent = new Intent(context,MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//        intent.putExtra("LEANFRONT_SETTINGS",true);
        context.startActivity(intent);
        Runtime.getRuntime().exit(0);
    }

    private String lockDatabase() {
        Context context = requireContext();
        VideoDbHelper dbh = VideoDbHelper.getInstance(context);
        if (dbh.lockDatabase())
            return null;
        return context.getString(R.string.msg_db_busy);
    }

    private String copyFile(File from, File to) {
        FileChannel inChannel;
        FileChannel outChannel;
        String ret = null;
        try {
            FileInputStream in = new FileInputStream(from);
            FileOutputStream out = new FileOutputStream(to);
            inChannel = in.getChannel();
            outChannel = out.getChannel();
            inChannel.transferTo(0, inChannel.size(), outChannel);
            inChannel.close();
            outChannel.close();
        } catch (Exception ex) {
            ret = ex.getMessage();
            Log.e(TAG, CLASS + " Exception: ",ex);
        }
        return ret;
    }

    @SuppressWarnings("SameParameterValue")
    private void restart(int key) {
        // restart the activity so the recent options below get appropriately
        // enabled or disabled
        Intent intent = new Intent(getContext(), SettingsActivity.class);
        intent.putExtra(KEY_EXPAND, key);
        requireContext().startActivity(intent);
        finishGuidedStepSupportFragments();
    }

    @Override
    public void onResume() {
        mustRestart = false;
        isActive = true;
        mPriorBackend = Settings.getString("pref_backend");
        mPriorHttpPort =  Settings.getString("pref_http_port");
        mPriorRowsize =  Settings.getString("pref_livetv_rowsize");
        mPriorParental =  Settings.getString("pref_video_parental");
        mPriorFilter =  Settings.getString("pref_filter");
        super.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mustRestart) {
            restartApp();
            return;
        }
        BackendCache.flush();
        if (!Objects.equals(mPriorBackend, Settings.getString("pref_backend"))
            || !Objects.equals(mPriorHttpPort, Settings.getString("pref_http_port"))
            || !Objects.equals(mPriorRowsize, Settings.getString("pref_livetv_rowsize"))
            || !Objects.equals(mPriorParental, Settings.getString("pref_video_parental"))
            || !Objects.equals(mPriorFilter, Settings.getString("pref_filter")))
            MainFragment.startFetch(-1, null, null, true);
        mPriorBackend = null;
        mPriorHttpPort = null;
        mPriorRowsize = null;
        mPriorParental = null;
        mPriorFilter = null;
        isActive = false;
        MainFragment.restartMythTask();
    }
}
