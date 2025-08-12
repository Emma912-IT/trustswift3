package school.trustswift3.Service;

import school.trustswift3.Entity.User;
import school.trustswift3.Entity.User.Role;
import java.util.List;

public interface UserService<UserRegistrationDTO> {
    User createUser(User user);
    User updateUser(Long id, User user);
    User getUserById(Long id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    List<User> getUsersByRole(Role role);
    void deleteUser(Long id) throws Throwable;
    User assignDriverRole(Long userId, String licenseNumber, String vehicleType);
    List<User> getAvailableDrivers();
    boolean existsByEmail(String email);

    <ParcelResponse, ParcelStatus> List<ParcelResponse> getUserParcels(Long userId, ParcelStatus status);

    <UserResponse> UserResponse registerUser(UserRegistrationDTO registrationDTO);
}