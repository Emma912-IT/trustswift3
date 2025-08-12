package school.trustswift3.ServiceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import school.trustswift3.Entity.User;
import school.trustswift3.Entity.User.Role;
import school.trustswift3.Service.UserService;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserServiceImpl userServiceImpl;

    @Override
    @Transactional
    public User createUser(User user) {
        return userServiceImpl.save(user);
    }

    private User save(User user) {
        return null;
    }

    @Override
    @Transactional
    public User updateUser(Long id, User user) {
        assert Objects.requireNonNull(userServiceImpl.findById(id)).isPresent();
        User existing = (User) userServiceImpl.findById(id)
                .orElseThrow();

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setPhone(user.getPhone());

        return userServiceImpl.save(existing);
    }

    private Optional<Object> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public User getUserById(Long id) {
        UserServiceImpl userRepository = null;
        return (User) userRepository.findById(id)
                .orElseThrow();
    }

    @Override
    public User getUserByEmail(String email) {
        return (User) userServiceImpl.findByEmail(email)
                .orElseThrow();
    }

    private Optional<Object> findByEmail(String email) {
        return Optional.empty();
    }

    @Override
    public List<User> getAllUsers() {
        return UserServiceImpl.findAll();
    }

    private static List<User> findAll() {
        return null;
    }

    @Override
    public List<User> getUsersByRole(Role role) {
        return userServiceImpl.findByRole(role);
    }

    private List<User> findByRole(Role role) {
        return null;
    }

    @Override
    @Transactional
    public void deleteUser(Long id) throws Throwable {
        if (!UserServiceImpl.existsById(id)) {
            throw new Throwable(String.valueOf(id));
        }
        UserServiceImpl.deleteById(id);
    }

    private static void deleteById(Long id) {

    }

    private static boolean existsById(Long id) {
        return false;
    }

    @Override
    @Transactional
    public User assignDriverRole(Long userId, String licenseNumber, String vehicleType) {
        User user = getUserById(userId);
        user.setRole(Role.DRIVER);
        user.setDriverLicense(licenseNumber);
        user.setVehicleType(vehicleType);
        return userServiceImpl.save(user);
    }

    /**
     */
    @Override
    public List<User> getAvailableDrivers() {
        return List.of();
    }

    /**
     */
    @Override
    public boolean existsByEmail(String email) {
        return false;
    }
}