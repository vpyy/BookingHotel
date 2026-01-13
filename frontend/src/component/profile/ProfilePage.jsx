import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import ApiService from '../../service/ApiService';

const ProfilePage = () => {
    const [user, setUser] = useState(null);
    const [error, setError] = useState(null);
    const navigate = useNavigate();

    useEffect(() => {
        const fetchUserProfile = async () => {
            try {
                // Gọi API để lấy thông tin user
                const response = await ApiService.getUserProfile();
                const userData = response.result; // Lấy dữ liệu user từ result
    
                if (!userData || !userData.id) {
                    throw new Error("User data is invalid");
                }
    
                // Gọi API để lấy danh sách bookings của user theo ID
                const userBookingsResponse = await ApiService.getUserBookings(userData.id);
                const userBookings = userBookingsResponse.result; // Lấy dữ liệu bookings từ result
    
                // Gộp thông tin user với bookings
                setUser({ ...userData, bookings: userBookings });
    
            } catch (error) {
                setError(error.response?.data?.message || error.message);
            }
        };
    
        fetchUserProfile();
    }, []);
    

    const handleLogout = () => {
        ApiService.logout();
        navigate('/home');
    };

    const handleEditProfile = () => {
        navigate('/edit-profile');
    };

    const getImageUrl = (filename) => {
        return `http://localhost:8080/hotel${filename}`; // API trả ảnh từ backend
      };
    return (
        <div className="profile-page">
            {user && <h2>Welcome, {user.name}</h2>}
            <div className="profile-actions">
                <button className="edit-profile-button" onClick={handleEditProfile}>Edit Profile</button>
                <button className="logout-button" onClick={handleLogout}>Logout</button>
            </div>
            {error && <p className="error-message">{error}</p>}
            {user && (
                <div className="profile-details">
                    <h3>My Profile Details</h3>
                    <p><strong>Email:</strong> {user.email}</p>
                    <p><strong>Phone Number:</strong> {user.phoneNumber}</p>
                </div>
            )}
            <div className="bookings-section">
                <h3>My Booking History</h3>
                <div className="booking-list">
    {user && user.bookings && user.bookings.length > 0 ? (
        user.bookings.map((booking) => (
            <div key={booking.id} className="booking-item">
                <p><strong>Booking Code:</strong> {booking.bookingConfirmationCode}</p>
                <p><strong>Check-in Date:</strong> {booking.checkInDate}</p>
                <p><strong>Check-out Date:</strong> {booking.checkOutDate}</p>
                <p><strong>Total Guests:</strong> {booking.totalNumOfGuest > 0 
                    ? booking.totalNumOfGuest 
                    : booking.numOfAdults + booking.numOfChildren}
                </p>

                {/* Kiểm tra xem có thông tin phòng không trước khi truy cập */}
                {booking.room ? (
                    <>
                        <p><strong>Room Type:</strong> {booking.room.roomType}</p>
                        <img src={getImageUrl(booking.room.roomPhotoUrl)} alt="Room" className="room-photo" />
                    </>
                ) : (
                    <p><strong>Room Info:</strong> Chưa có thông tin phòng.</p>
                )}
            </div>
        ))
    ) : (
        <p>No bookings found.</p>
    )}
</div>

            </div>
        </div>
    );
};

export default ProfilePage;