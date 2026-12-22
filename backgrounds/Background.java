public interface Background {

    double getShiftX();
    double getShiftY();

    void setShiftX(double shiftX);
    void setShiftY(double shiftY);

    void update(Universe universe, long actual_delta_time);
}