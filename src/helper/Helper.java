package helper;

import java.awt.*;

public class Helper {

    // A central place for all UI colors to ensure a consistent theme.

    // Color for seats currently selected by the user.
    public static final Color COLOR_SELECTED = new Color(180, 255, 171);

    // Color for seats reserved by a male passenger.
    public static final Color COLOR_MAN = new Color(45, 199, 229);

    // Color for seats reserved by a female passenger.
    public static final Color COLOR_WOMAN = new Color(255, 155, 246);

    // Color for seats that are available.
    public static final Color COLOR_EMPTY = new Color(166, 167, 170);

    // UI color for business class seats on a plane.
    public static final Color COLOR_BUSINESS = new Color(255,215,0);

    // UI color for premium class seats on a plane.
    public static final Color COLOR_PREMIUM = new Color(125,206,235);

    // UI color for economy class seats on a plane.
    public static final Color COLOR_ECO = new Color(247,255,255);

    // Color for seats that are already booked and unavailable.
    public static final Color COLOR_FULL = new Color(255,76,63);

    // Color for seats reserved by the current user in a different session (not used, but defined).
    public static final Color COLOR_RESERVED = new Color(150, 150, 150);
}