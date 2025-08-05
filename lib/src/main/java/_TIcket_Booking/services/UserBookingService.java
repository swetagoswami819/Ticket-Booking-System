package _TIcket_Booking.services;
import java.io.File;

import java.util.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import _TIcket_Booking.entities.User;

public class UserBookingService{
	private User user;
	
	private List<User> userList;
	
	//to map the user and de-serialized it
	private static final ObjectMapper objectMapper = new  ObjectMapper();
	
	
	
	private static final String USERS_PATH = "../localDb/users.json";
	
	//constructor--
	public UserBookingService(User user) throws IOException {
		this.user=user;
		File users = new File(USERS_PATH);
		userList= objectMapper.readValue(users,new TypeReference<List<User>>() {});
	}
	
	//login method--
	
	public Boolean loginUser() {
		Optional<User> foundUser = userList.stream().filter(user1->{
		return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(),user1.getHashedPassword());
				
		}).findFirst();
		return foundUser.isPresent();
	}
	
	
	//signup method--
	public Boolean signUp(User user1) {
		try {
			userList.add(user1);
			saveUserListToFile();
			return Boolean.TRUE;
		}
		catch(IOException ex){
			return Boolean.FALSE;	
		}
		
	}

}
