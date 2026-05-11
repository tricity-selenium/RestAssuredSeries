package lesson_24_Scenario;

public class UserMapper {
	
	public static UserUpdateRequest mapping(UserResponse response) {

        UserUpdateRequest request = new UserUpdateRequest();
        
        request.setId(response.getId());
        request.setName(response.getName());
        request.setEmail(response.getEmail());
        request.setPhone(response.getPhone());
        request.setAddress(response.getAddress());
        // map only required fields

        return request;
    }

}
