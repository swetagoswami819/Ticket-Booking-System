package _TIcket_Booking.services;
import java.io.File;
import java.io.IOException;
import _TIcket_Booking.util.UserServiceUtil;
 

import java.util.*;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import _TIcket_Booking.entities.Ticket;
import _TIcket_Booking.entities.Train;
import _TIcket_Booking.entities.User;





public class UserBookingService{
	private User user;

	
	
	private List<User> userList;
	 
	
	
	//to map the user and de-serialized it
	private static final ObjectMapper objectMapper = new  ObjectMapper();
	
	
	
	private static final String USERS_PATH = "c:/Users/Giriraj/OneDrive/Desktop/TIcket_Booking/lib/src/main/java/_TIcket_Booking/localDb/users.json";
	
	//constructor--
	public UserBookingService(User user) throws IOException {
		this.user=user;
		this.userList = loadUsers();
	}

	public UserBookingService() throws IOException {
			this.userList = loadUsers();
	}

	public List<User> loadUsers() throws IOException{

		File users = new File(USERS_PATH);
		return objectMapper.readValue(users,new TypeReference<List<User>>() {});
	}
	
	//login method--
	
	public Boolean loginUser() {
		Optional<User> foundUser = userList.stream().filter(user1->{
		return user1.getName().equalsIgnoreCase(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(),user1.getHashedPassword());
				
		}).findFirst();
		return foundUser.isPresent();
	}
	
	
	//signup method--
	public  Boolean signUp(User user1) {
		 
		try {
			userList.add(user1);
			saveUserListToFile();
			return Boolean.TRUE;
		}
		catch(IOException ex){
			return Boolean.FALSE;	
		}
		
	}

	public List<Train> getTrains(String source , String Destination){
		try{
			TrainService trainService = new TrainService();
			return trainService.searchtrains(source, Destination);
		}
		catch(Exception e){
			System.out.println("There is something wrong!");
			return null;
		}
		
	}

   	//fetch the seats of the train selected by user--
    public List<List<Integer>> fetchSeats(Train train){
            return train.getSeats();
    }

	//serialize the data of user from list to json format--
	public void saveUserListToFile() throws IOException {
		File usersFile = new File(USERS_PATH);
		
		objectMapper.writeValue(usersFile,userList);
	}

	public void fetchBooking(){
		user.printTicket();
	}

   //Book the seat in a train
    public Boolean bookTrainSeat(Train train , int row, int col){
		try{
			TrainService trainService = new TrainService();
			List<List<Integer>>seats=train.getSeats();
			if(row>=0 && row<seats.size() && col>0 && col<seats.get(row).size()){
				if(seats.get(row).get(col)==0){
					seats.get(row).set(col,1);
					//trainService.setSeats(col);
					trainService.addTrain(train);
					return true; //Booked successfully
				}
				else{
					return false; //Already Booked
				}
		
			}
			else{
				return false; //Invalid row or column
			}
	    }
	    catch(IOException e){
		    return Boolean.FALSE;  //Exception 
	    }
   }

    public boolean cancelBooking(Train train){
    Scanner sc= new Scanner(System.in);
	
    System.out.println("Enter the ticket Id to cancel your booking");
    String ticketid=sc.next();
	sc.close();


    if(ticketid==null || ticketid.isEmpty()){
        System.out.println("Invalid Ticket Id");
        return Boolean.FALSE;
    }
    String finalTicketId= ticketid;
    boolean removed= user.getTicketsBooked().removeIf(ticket->ticket.getTicketId().equalsIgnoreCase(finalTicketId));


    if(removed){
        System.out.println("Booking Cancelled Successfully");
        return Boolean.TRUE;
    }
    else{
        System.out.println("Can't Cancel your Booking");
        return Boolean.FALSE;
    }
	
  }


   public void addTicket( String ticketId,String userId, String source, String destination, String dateOfTravel, Train train) {
    boolean added = false;

    for (User u : userList) {
        if (u.getUserId().equals(userId)) {   // ✅ direct match
            Ticket ticket = new Ticket(
                ticketId,
                u.getUserId(),
                source,
                destination,
                dateOfTravel,
                train
            );
            u.getTicketsBooked().add(ticket);
            System.out.println("✅ Ticket added for " + u.getName() + ", total tickets: " + u.getTicketsBooked().size());
            added = true;
            break;
        }
    }

    if (!added) {
        System.out.println("❌ User not found: " + userId);
    }

    try {
        saveUserListToFile();
        System.out.println("User list saved ✅");
    } catch (IOException e) {
        System.out.println("❌ Error while saving: " + e.getMessage());
    }
}


}
