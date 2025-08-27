package _TIcket_Booking.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.UUID;




@JsonIgnoreProperties(ignoreUnknown = true)
public class Ticket {
	private String ticketId;
	private String userId;
	private String source;
	private String Destination;
	private String dateOfTravel;
	private Train train;


	
	public Ticket() {}
	
	public Ticket(String ticketId, String userId, String source , String destination , String dateOfTravel, Train train) {
		this.ticketId=ticketId;
		this.userId=userId;
		this.source=source;
		this.Destination=destination;
		this.dateOfTravel=dateOfTravel;
		this.train=train;
	}

	
	public String getTicketInfo() {
		return String.format("Ticket ID : %s belongs to User %s from %s to %s on %s",ticketId, userId, source, Destination ,dateOfTravel);
		
	}
	
	public String getTicketId() {
		return ticketId;
	}
	
	public void setTicketId(String ticketId) {
		this.ticketId=ticketId;
		
	}
	
	public String getSource() {
		return source;
	}
	
	public String getUserId() {
		return userId;
	}
	
	public String getDestination() {
		return Destination;
	}
	
	public String getDateOfTravel() {
		return dateOfTravel;
	}
	
	public Train getTrain() {
		return train;
	}

	public void setSource(String source) {
		this.source=source;
	}
	
	public void setUserId(String userId) {
		this.userId=userId;
	}
	
	public void setDestination(String destination) {
		this.Destination=destination;
	
	}
	
	public void setDateOfTravel(String dateOfTravel) {
		this.dateOfTravel=dateOfTravel;
	}
	
	public void setTrain(Train train){
		this.train=train;
	}

	
}



