package com.kusum.gatherly.core;

public final class Constants {
    private Constants() { }

    public static final String PREFS_NAME = "gatherly_session";
    public static final String DB_NAME = "gatherly_db";

    // Navigation argument keys
    public static final String ARG_EVENT_ID = "eventId";
    public static final String ARG_BOOKING_ID = "bookingId";

    public static final int HOME_RECOMMENDATION_COUNT = 5;
    public static final int SIMILAR_EVENTS_COUNT = 5;
}
