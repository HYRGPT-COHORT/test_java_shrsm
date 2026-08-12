package com.airplane.ticket.util;

public final class AirplaneQueryMapper {

    private AirplaneQueryMapper() {
    }



    public static final String SELECT_USER_COUNT_BY_USERNAME_QUERY =
            "SELECT COUNT(*) " +
                    "FROM users " +
                    "WHERE username = ?";

    public static final String INSERT_USER_QUERY =
            "INSERT INTO users " +
                    "(username, password, role) " +
                    "VALUES (?, ?, ?)";

    public static final String SELECT_USER_BY_ID_QUERY =
            "SELECT user_id, username, password, role " +
                    "FROM users " +
                    "WHERE user_id = ?";

    public static final String SELECT_USER_BY_USERNAME_QUERY =
            "SELECT user_id, username, password, role " +
                    "FROM users " +
                    "WHERE username = ?";

    public static final String LOGIN_QUERY =
            "SELECT user_id, username, password, role " +
                    "FROM users " +
                    "WHERE username = ? " +
                    "AND password = ?";

    public static final String UPDATE_USER_QUERY =
            "UPDATE users " +
                    "SET username = ?, password = ?, role = ? " +
                    "WHERE user_id = ?";

    public static final String DELETE_USER_QUERY =
            "DELETE FROM users " +
                    "WHERE user_id = ?";

    public static final String SELECT_ALL_USERS_QUERY =
            "SELECT user_id, username, password, role " +
                    "FROM users";

    public static final String DELETE_USER_BY_USERNAME_QUERY =
            "DELETE FROM users " +
                    "WHERE username = ?";

    public static final String INSERT_TICKET_QUERY =
            "INSERT INTO tickets " +
                    "(pnr, booking_id, passenger_name, flight_id, seat_number, " +
                    "ticket_class, price, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    public static final String UPDATE_TICKET_QUERY =
            "UPDATE tickets " +
                    "SET pnr = ?, booking_id = ?, passenger_name = ?, flight_id = ?, " +
                    "seat_number = ?, ticket_class = ?, price = ?, status = ? " +
                    "WHERE ticket_id = ?";

    public static final String DELETE_TICKET_QUERY =
            "DELETE FROM tickets " +
                    "WHERE ticket_id = ?";

    public static final String SELECT_TICKET_BY_ID_QUERY =
            "SELECT ticket_id, pnr, booking_id, passenger_name, flight_id, " +
                    "seat_number, ticket_class, price, status " +
                    "FROM tickets " +
                    "WHERE ticket_id = ?";

    public static final String SELECT_TICKET_BY_PNR_QUERY =
            "SELECT ticket_id, pnr, booking_id, passenger_name, flight_id, " +
                    "seat_number, ticket_class, price, status " +
                    "FROM tickets " +
                    "WHERE pnr = ?";

    public static final String SELECT_ALL_TICKETS_QUERY =
            "SELECT ticket_id, pnr, booking_id, passenger_name, flight_id, " +
                    "seat_number, ticket_class, price, status " +
                    "FROM tickets";

    public static final String SELECT_TICKETS_BY_BOOKING_ID_QUERY =
            "SELECT ticket_id, pnr, booking_id, passenger_name, flight_id, " +
                    "seat_number, ticket_class, price, status " +
                    "FROM tickets " +
                    "WHERE booking_id = ?";

    // =========================
    // Booking queries
    // =========================

//    public static final String INSERT_BOOKING_QUERY =
//            "INSERT INTO bookings " +
//                    "(user_id, flight_id, booking_date, total_amount, status) " +
//                    "VALUES (?, ?, ?, ?, ?)";

//    public static final String UPDATE_BOOKING_QUERY =
//            "UPDATE bookings " +
//                    "SET user_id = ?, " +
//                    "flight_id = ?, " +
//                    "booking_date = ?, " +
//                    "total_amount = ?, " +
//                    "status = ? " +
//                    "WHERE booking_id = ?";

//    public static final String DELETE_BOOKING_BY_ID_QUERY =
//            "DELETE FROM bookings " +
//                    "WHERE booking_id = ?";

//    public static final String SELECT_BOOKING_BY_ID_QUERY =
//            "SELECT booking_id, user_id, flight_id, booking_date, " +
//                    "total_amount, status " +
//                    "FROM bookings " +
//                    "WHERE booking_id = ?";

//    public static final String SELECT_ALL_BOOKINGS_QUERY =
//            "SELECT booking_id, user_id, flight_id, booking_date, " +
//                    "total_amount, status " +
//                    "FROM bookings";

//    public static final String SELECT_BOOKINGS_BY_USER_ID_QUERY =
//            "SELECT booking_id, user_id, flight_id, booking_date, " +
//                    "total_amount, status " +
//                    "FROM bookings " +
//                    "WHERE user_id = ?";

    public static final String SELECT_BOOKING_BY_FLIGHT_ID_QUERY =
            "SELECT booking_id, user_id, flight_id, booking_date, " +
                    "total_amount, status " +
                    "FROM bookings " +
                    "WHERE flight_id = ?";


//    public static final String SELECT_ALL_BOOKING_QUERY =
//            SELECT_ALL_BOOKINGS_QUERY;


//    public static final String SELECT_FLIGHT_COUNT_BY_NUMBER_QUERY =
//            "SELECT COUNT(*) " +
//                    "FROM flights " +
//                    "WHERE flight_number = ?";

//    public static final String INSERT_FLIGHT_QUERY =
//            "INSERT INTO flights " +
//                    "(flight_number, departure_city, arrival_city, departure_date, price) " +
//                    "VALUES (?, ?, ?, ?, ?)";

//    public static final String UPDATE_FLIGHT_QUERY =
//            "UPDATE flights " +
//                    "SET flight_number = ?, " +
//                    "departure_city = ?, " +
//                    "arrival_city = ?, " +
//                    "departure_date = ?, " +
//                    "price = ? " +
//                    "WHERE flight_id = ?";

//    public static final String DELETE_FLIGHT_QUERY =
//            "DELETE FROM flights " +
//                    "WHERE flight_id = ?";

//    public static final String SELECT_FLIGHT_BY_ID_QUERY =
//            "SELECT flight_id, flight_number, departure_city, " +
//                    "arrival_city, departure_date, price " +
//                    "FROM flights " +
//                    "WHERE flight_id = ?";

//    public static final String SELECT_ALL_FLIGHTS_QUERY =
//            "SELECT flight_id, flight_number, departure_city, " +
//                    "arrival_city, departure_date, price " +
//                    "FROM flights";

//    public static final String SEARCH_FLIGHTS_QUERY =
//            "SELECT flight_id, flight_number, departure_city, " +
//                    "arrival_city, departure_date, price " +
//                    "FROM flights " +
//                    "WHERE departure_city = ? " +
//                    "AND arrival_city = ? " +
//                    "AND departure_date = ?";
//    public static final String DELETE_BOOKING_QUERY=
//            "DELETE FROM bookings " +
//                    "WHERE booking_id = ?";
//    public static final String SELECT_BOOKINGS_BY_FLIGHT_ID_QUERY=
//            "SELECT COUNT(*) " +
//                    "FROM users " +
//                    "WHERE flight_id = ?";
//public static final String SELECT_FLIGHT_COUNT_BY_NUMBER_QUERY =
//        "SELECT COUNT(*) FROM flight WHERE flight_number = ?";

//    public static final String INSERT_FLIGHT_QUERY =
//            "INSERT INTO flight " +
//                    "(flight_number, source, destination, departure_time, " +
//                    "arrival_time, capacity, price_per_seat) " +
//                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

//    public static final String UPDATE_FLIGHT_QUERY =
//            "UPDATE flight SET " +
//                    "flight_number = ?, " +
//                    "source = ?, " +
//                    "destination = ?, " +
//                    "departure_time = ?, " +
//                    "arrival_time = ?, " +
//                    "capacity = ?, " +
//                    "price_per_seat = ? " +
//                    "WHERE flight_id = ?";

//    public static final String DELETE_FLIGHT_QUERY =
//            "DELETE FROM flight " +
//                    "WHERE flight_id = ?";

//    public static final String SELECT_FLIGHT_BY_ID_QUERY =
//            "SELECT flight_id, flight_number, source, destination, " +
//                    "flight_date, departure_time, arrival_time, capacity, " +
//                    "price_per_seat " +
//                    "FROM flight " +
//                    "WHERE flight_id = ?";

//    public static final String SELECT_ALL_FLIGHTS_QUERY =
//            "SELECT flight_id, flight_number, source, destination, " +
//                    "departure_time, arrival_time, capacity, price_per_seat " +
//                    "FROM flight";

//    public static final String SEARCH_FLIGHTS_QUERY =
//            "SELECT flight_id, flight_number, source, destination, " +
//                    "departure_time, arrival_time, capacity, price_per_seat " +
//                    "FROM flight " +
//                    "WHERE LOWER(source) = LOWER(?) " +
//                    "AND LOWER(destination) = LOWER(?) " +
//                    "ORDER BY departure_time";
    public static final String INSERT_BOOKING_QUERY =
            "INSERT INTO booking " +
                    "(booking_date, journey_date, seats, total_price, " +
                    "status, flight_id, user_id) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

    public static final String UPDATE_BOOKING_QUERY =
            "UPDATE booking " +
                    "SET booking_date = ?, " +
                    "journey_date = ?, " +
                    "seats = ?, " +
                    "total_price = ?, " +
                    "status = ?, " +
                    "flight_id = ?, " +
                    "user_id = ? " +
                    "WHERE booking_id = ?";

    public static final String DELETE_BOOKING_QUERY =
            "DELETE FROM booking " +
                    "WHERE booking_id = ?";

    public static final String SELECT_BOOKING_BY_ID_QUERY =
            "SELECT booking_id, booking_date, journey_date, seats, " +
                    "total_price, status, flight_id, user_id " +
                    "FROM booking " +
                    "WHERE booking_id = ?";

    public static final String SELECT_ALL_BOOKINGS_QUERY =
            "SELECT booking_id, booking_date, journey_date, seats, " +
                    "total_price, status, flight_id, user_id " +
                    "FROM booking " +
                    "ORDER BY booking_id DESC";

//    public static final String DELETE_FLIGHT_QUERY =
//            "DELETE FROM flight WHERE flight_id = ?";

    public static final String SELECT_BOOKINGS_BY_USER_ID_QUERY =
            "SELECT booking_id, booking_date, journey_date, seats, " +
                    "total_price, status, flight_id, user_id " +
                    "FROM booking " +
                    "WHERE user_id = ? " +
                    "ORDER BY booking_id DESC";

    public static final String SELECT_BOOKINGS_BY_FLIGHT_ID_QUERY =
            "SELECT booking_id, booking_date, journey_date, seats, " +
                    "total_price, status, flight_id, user_id " +
                    "FROM booking " +
                    "WHERE flight_id = ? " +
                    "ORDER BY booking_id DESC";

    public static final String SELECT_FLIGHT_COUNT_BY_NUMBER_QUERY =
            "SELECT COUNT(*) " +
                    "FROM flight " +
                    "WHERE flight_number = ?";

    public static final String INSERT_FLIGHT_QUERY =
            "INSERT INTO flight " +
                    "(flight_number, source, destination, departure_time, " +
                    "arrival_time, capacity, price_per_seat) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

    public static final String UPDATE_FLIGHT_QUERY =
            "UPDATE flight " +
                    "SET flight_number = ?, " +
                    "source = ?, " +
                    "destination = ?, " +
                    "departure_time = ?, " +
                    "arrival_time = ?, " +
                    "capacity = ?, " +
                    "price_per_seat = ? " +
                    "WHERE flight_id = ?";

    public static final String DELETE_FLIGHT_QUERY =
            "DELETE FROM flight " +
                    "WHERE flight_id = ?";

    public static final String SELECT_FLIGHT_BY_ID_QUERY =
            "SELECT flight_id, flight_number, source, destination, " +
                    "departure_time, arrival_time, capacity, price_per_seat " +
                    "FROM flight " +
                    "WHERE flight_id = ?";

    public static final String SELECT_ALL_FLIGHTS_QUERY =
            "SELECT flight_id, flight_number, source, destination, " +
                    "departure_time, arrival_time, capacity, price_per_seat " +
                    "FROM flight " +
                    "ORDER BY flight_number";

    public static final String SEARCH_FLIGHTS_QUERY =
            "SELECT flight_id, flight_number, source, destination, " +
                    "departure_time, arrival_time, capacity, price_per_seat " +
                    "FROM flight " +
                    "WHERE LOWER(source) = LOWER(?) " +
                    "AND LOWER(destination) = LOWER(?) " +
                    "ORDER BY departure_time";


}
