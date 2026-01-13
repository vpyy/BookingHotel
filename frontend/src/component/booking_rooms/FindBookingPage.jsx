import React, { useState } from 'react';
import ApiService from '../../service/ApiService'; // Đảm bảo đường dẫn đúng

const FindBookingPage = () => {
    const [confirmationCode, setConfirmationCode] = useState('');
    const [bookingDetails, setBookingDetails] = useState(null);
    const [error, setError] = useState(null);

    const handleSearch = async () => {
        if (!confirmationCode.trim()) {
            setError("Please enter a booking confirmation code");
            setTimeout(() => setError(''), 5000);
            return;
        }

        try {
            const response = await ApiService.getBookingByConfirmationCode(confirmationCode);

            if (response?.result) {
                setBookingDetails(response.result);
                setError(null);
            } else {
                setBookingDetails(null);
                setError("No booking found with this confirmation code.");
            }
        } catch (error) {
            setBookingDetails(null);
            setError(error.response?.data?.message || "An error occurred.");
            setTimeout(() => setError(''), 5000);
        }
    };

    const getImageUrl = (filename) => {
        return `http://localhost:8080/hotel${filename}`; // API trả ảnh từ backend
      };

    return (
        <div className="find-booking-page">
            <h2>Find Booking</h2>
            <div className="search-container">
                <input
                    required
                    type="text"
                    placeholder="Enter your booking confirmation code"
                    value={confirmationCode}
                    onChange={(e) => setConfirmationCode(e.target.value)}
                />
                <button onClick={handleSearch}>Find</button>
            </div>
            {error && <p style={{ color: 'red' }}>{error}</p>}
            {bookingDetails && (
                <div className="booking-details">
                    <h3>Booking Details</h3>
                    <p><strong>Confirmation Code:</strong> {bookingDetails?.bookingConfirmationcode}</p>
                    <p><strong>Check-in Date:</strong> {bookingDetails?.checkInDate}</p>
                    <p><strong>Check-out Date:</strong> {bookingDetails?.checkOutDate}</p>
                    <p><strong>Num Of Adults:</strong> {bookingDetails?.numOfAdults}</p>
                    <p><strong>Num Of Children:</strong> {bookingDetails?.numOfChildren}</p>

                    {/* Kiểm tra user trước khi truy cập */}
                    {bookingDetails?.user && (
                        <>
                            <br />
                            <hr />
                            <br />
                            <h3>Booker Details</h3>
                            <div>
                                <p><strong>Name:</strong> {bookingDetails.user.name}</p>
                                <p><strong>Email:</strong> {bookingDetails.user.email}</p>
                                <p><strong>Phone Number:</strong> {bookingDetails.user.phoneNumber}</p>
                            </div>
                        </>
                    )}

                    {/* Kiểm tra room trước khi truy cập */}
                    {bookingDetails?.room && (
                        <>
                            <br />
                            <hr />
                            <br />
                            <h3>Room Details</h3>
                            <div>
                                <p><strong>Room Type:</strong> {bookingDetails.room.roomType}</p>
                                {bookingDetails.room.roomPhotoUrl ? (
                                    <img src={getImageUrl(bookingDetails.room.roomPhotoUrl)} alt="Room" />
                                ) : (
                                    <p>No room image available</p>
                                )}
                            </div>
                        </>
                    )}
                </div>
            )}
        </div>
    );
};

export default FindBookingPage;
