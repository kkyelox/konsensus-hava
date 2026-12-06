package com.kkyelox.hava;

/** WMO kodu → çizim ikon + havaya göre widget arka planı. */
public final class Icons {
    private Icons() {}

    public static int of(int c, boolean day) {
        if (c < 0) return day ? R.drawable.wx_partly : R.drawable.wx_partly_n;
        if (c == 0) return day ? R.drawable.wx_clear : R.drawable.wx_clear_n;
        if (c == 1) return day ? R.drawable.wx_few : R.drawable.wx_few_n;
        if (c == 2) return day ? R.drawable.wx_partly : R.drawable.wx_partly_n;
        if (c == 3) return R.drawable.wx_overcast;
        if (c == 45 || c == 48) return R.drawable.wx_fog;
        if (c == 51) return R.drawable.wx_rain1;
        if (c == 53 || c == 55 || c == 61) return R.drawable.wx_rain2;
        if (c == 63) return R.drawable.wx_rain3;
        if (c == 65) return R.drawable.wx_rain4;
        if (c == 56 || c == 57) return R.drawable.wx_sleet1;
        if (c == 66) return R.drawable.wx_sleet2;
        if (c == 67) return R.drawable.wx_sleet3;
        if (c == 71 || c == 77) return R.drawable.wx_snow1;
        if (c == 73) return R.drawable.wx_snow3;
        if (c == 75 || c == 86) return R.drawable.wx_snow4;
        if (c == 85) return R.drawable.wx_snow2;
        if (c == 80) return day ? R.drawable.wx_shower2 : R.drawable.wx_shower_n2;
        if (c == 81) return day ? R.drawable.wx_shower3 : R.drawable.wx_shower_n3;
        if (c == 82) return day ? R.drawable.wx_shower4 : R.drawable.wx_shower_n4;
        if (c >= 95) return R.drawable.wx_thunder;
        return R.drawable.wx_overcast;
    }

    public static int bg(int c, boolean day) {
        if (c >= 95) return R.drawable.bg_storm;
        if ((c >= 71 && c <= 77) || c == 85 || c == 86) return R.drawable.bg_snow;
        if (c >= 51) return R.drawable.bg_rain;
        if (!day) return R.drawable.bg_night;
        if (c >= 3) return R.drawable.bg_cloud;
        return R.drawable.bg_clear;
    }
}
