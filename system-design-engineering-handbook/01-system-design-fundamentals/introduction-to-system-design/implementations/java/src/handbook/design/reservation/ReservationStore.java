package handbook.design.reservation;

import handbook.design.reservation.Reservation.Request;
import handbook.design.reservation.Reservation.Result;

/** Applies one reservation and its retry semantics as one state transition. */
public interface ReservationStore {
    Result reserve(Request request);
}
