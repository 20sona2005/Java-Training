

-- 1. DATABASE CREATION

CREATE DATABASE AirlineDB;

USE AirlineDB;


-- 2. TABLE CREATION

CREATE TABLE Flight (
    FlightID INT PRIMARY KEY,
    FlightName VARCHAR(50),
    Source VARCHAR(50),
    Destination VARCHAR(50)
) ENGINE = InnoDB;


CREATE TABLE Passenger (
    PassengerID INT PRIMARY KEY,
    PassengerName VARCHAR(50)
) ENGINE = InnoDB;


CREATE TABLE Seat (
    SeatID INT PRIMARY KEY,
    FlightID INT,
    SeatNumber VARCHAR(10),
    SeatStatus VARCHAR(20) DEFAULT 'Available',
    FOREIGN KEY (FlightID) REFERENCES Flight(FlightID),
    UNIQUE (FlightID, SeatNumber)
) ENGINE = InnoDB;


CREATE TABLE Booking (
    BookingID INT PRIMARY KEY AUTO_INCREMENT,
    PassengerID INT,
    FlightID INT,
    SeatID INT,
    Fare DECIMAL(10,2),
    BookingDate DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (PassengerID) REFERENCES Passenger(PassengerID),
    FOREIGN KEY (FlightID) REFERENCES Flight(FlightID),
    FOREIGN KEY (SeatID) REFERENCES Seat(SeatID),
    UNIQUE (SeatID)
) ENGINE = InnoDB;


-- 3. INSERT SAMPLE RECORDS

INSERT INTO Flight VALUES
(1, 'Air India 101', 'Chennai', 'Delhi'),
(2, 'IndiGo 202', 'Chennai', 'Mumbai');


INSERT INTO Passenger VALUES
(1, 'Arun'),
(2, 'Priya'),
(3, 'Rahul'),
(4, 'Sneha'),
(5, 'Kiran');


INSERT INTO Seat VALUES
(101, 1, 'A1', 'Available'),
(102, 1, 'A2', 'Available'),
(103, 1, 'A3', 'Available'),
(104, 1, 'A4', 'Available'),
(105, 2, 'B1', 'Available'),
(106, 2, 'B2', 'Available');


-- 4. TASK 1: BOOKING TRANSACTION PROCEDURE

DELIMITER //

CREATE PROCEDURE BookSeat(
    IN p_passenger_id INT,
    IN p_flight_id INT,
    IN p_seat_id INT,
    IN p_fare DECIMAL(10,2)
)
BEGIN
    DECLARE v_status VARCHAR(20);
    DECLARE v_flight_id INT;

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    START TRANSACTION;

    SELECT SeatStatus, FlightID
    INTO v_status, v_flight_id
    FROM Seat
    WHERE SeatID = p_seat_id
    FOR UPDATE;

    IF v_status <> 'Available' OR v_flight_id <> p_flight_id THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Seat is not available';
    END IF;

    INSERT INTO Booking
    (PassengerID, FlightID, SeatID, Fare)
    VALUES
    (p_passenger_id, p_flight_id, p_seat_id, p_fare);

    UPDATE Seat
    SET SeatStatus = 'Booked'
    WHERE SeatID = p_seat_id;

    COMMIT;
END //

DELIMITER ;


-- Execute first booking

CALL BookSeat(1, 1, 101, 15000.00);


-- 5. VERIFY FIRST BOOKING

SELECT * FROM Booking;

SELECT * FROM Seat;


-- 6. TASK 2: TWO-SESSION LOCKING EXPERIMENT
START TRANSACTION;

SELECT *
FROM Seat
WHERE SeatID = 102
FOR UPDATE;

INSERT INTO Booking
(PassengerID, FlightID, SeatID, Fare)
VALUES
(2, 1, 102, 12000.00);

UPDATE Seat
SET SeatStatus = 'Booked'
WHERE SeatID = 102;

COMMIT;

START TRANSACTION;

SELECT *
FROM Seat
WHERE SeatID = 102
FOR UPDATE;

SELECT *
FROM Seat
WHERE SeatID = 102;

ROLLBACK;

INSERT INTO Booking
(PassengerID, FlightID, SeatID, Fare)
VALUES
(3, 1, 103, 12000.00),
(4, 1, 104, 9000.00),
(5, 2, 105, 15000.00),
(1, 2, 106, 11000.00);

UPDATE Seat
SET SeatStatus = 'Booked'
WHERE SeatID IN (103, 104, 105, 106);


-- 7. TASK 3: RANK AND DENSE_RANK

SELECT
    f.FlightName,
    p.PassengerName,
    b.Fare,

    RANK() OVER (
        PARTITION BY b.FlightID
        ORDER BY b.Fare DESC
    ) AS Fare_Rank,

    DENSE_RANK() OVER (
        PARTITION BY b.FlightID
        ORDER BY b.Fare DESC
    ) AS Dense_Fare_Rank

FROM Booking b

JOIN Passenger p
ON b.PassengerID = p.PassengerID

JOIN Flight f
ON b.FlightID = f.FlightID

ORDER BY b.FlightID, b.Fare DESC;


-- 8. TASK 4: CTE WITH RUNNING TOTAL

WITH FlightRevenue AS
(
    SELECT
        f.FlightName,
        p.PassengerName,
        b.FlightID,
        b.Fare

    FROM Booking b

    JOIN Passenger p
    ON b.PassengerID = p.PassengerID

    JOIN Flight f
    ON b.FlightID = f.FlightID
)

SELECT
    FlightName,
    PassengerName,
    Fare,

    SUM(Fare) OVER (
        PARTITION BY FlightID
        ORDER BY Fare DESC
        ROWS BETWEEN UNBOUNDED PRECEDING
        AND CURRENT ROW
    ) AS Running_Total

FROM FlightRevenue

ORDER BY FlightID, Fare DESC;


-- 9. TASK 5: CORRELATED SUBQUERY
-- Passengers whose fare is above their
-- respective flight's average fare.

SELECT
    p.PassengerName,
    f.FlightName,
    b.Fare

FROM Booking b

JOIN Passenger p
ON b.PassengerID = p.PassengerID

JOIN Flight f
ON b.FlightID = f.FlightID

WHERE b.Fare >
(
    SELECT AVG(b2.Fare)
    FROM Booking b2
    WHERE b2.FlightID = b.FlightID
);


-- 10. FINAL VERIFICATION

SELECT * FROM Flight;

SELECT * FROM Passenger;

SELECT * FROM Seat;

SELECT * FROM Booking;


