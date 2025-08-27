package _TIcket_Booking;

import java.io.IOException;
import java.util.*;

import _TIcket_Booking.entities.*;

import _TIcket_Booking.services.UserBookingService;
import _TIcket_Booking.util.UserServiceUtil;


public class App {
	public static void main(String[] args) {

		System.out.println("Running Train Booking System");

		Scanner sc = new Scanner(System.in);
		int option = 0;
		UserBookingService userBookingService;
		try {
			userBookingService = new UserBookingService();

		} catch (IOException e) {
			System.out.println(e);
			System.out.println("There is something Wrong");
			sc.close();
			return;

		}

		Train trainSelectedForBooking = null;
		String source=null;
		String dest=null;
		String userId=null;
		String dateOfTravel="2023-10-10"; //hardcoded for now

		while (option != 7) {
			System.out.println("Choose Option");
			System.out.println("1.Sign Up");
			System.out.println("2. Login");
			System.out.println("3. Fetch Booking");
			System.out.println("4. Search Trains");
			System.out.println("5. Book a Seat");
			System.out.println("6. Cancel my Booking");
			System.out.println("7. Exit the App");
			option = sc.nextInt();
			switch (option) {
				case 1:
					System.out.println("Enter your name to SignUp");
					String nameToSignUp = sc.next();
					System.out.println("Enter the password to SignUp");
					String passwordToSignup = sc.next();
                    userId=UUID.randomUUID().toString();
                
					User userToSignUp = new User(nameToSignUp, passwordToSignup,
							UserServiceUtil.hashPassword(passwordToSignup), new ArrayList<>(),userId);
					userBookingService.signUp(userToSignUp);
					break;

				case 2:
					System.out.println("Enter the username to login");
					String nameToLogin = sc.next();
					System.out.println("Enter the password to SignUp");
					String passwordToLogin = sc.next();
					User userToLogin = new User(nameToLogin, passwordToLogin,
							UserServiceUtil.hashPassword(passwordToLogin), new ArrayList<>(),
							UUID.randomUUID().toString());
					try {
						userBookingService = new UserBookingService(userToLogin);
						if (userBookingService.loginUser()) {
							System.out.println("Login successful!");
						} else {
							System.out.println("Login failed! Username or password incorrect.");
						}
					} catch (Exception e) {
						System.out.println("Error during login: " + e.getMessage());
						return;
					}
					break;

				case 3:
					System.out.println("Fetching Your Bookings");
					userBookingService.fetchBooking();
					break;

				case 4:
					System.out.println("Type your source station");
					source = sc.next();
					System.out.println("Type your destination station");
					dest = sc.next();
					List<Train> trains = userBookingService.getTrains(source, dest);

					if (trains == null || trains.isEmpty()) {
						System.out.println("No trains found for the given source and destination.");
						break;
					}
					int index = 1;
					for (Train t : trains) {
						System.out.println(index + " Train Id : " + t.getTrainId());
						String sourceLower = source.toLowerCase();
						String destLower = dest.toLowerCase();

						boolean printStations = false;
						for (Map.Entry<String, String> entry : t.getStationTimes().entrySet()) {
							String station = entry.getKey().toLowerCase();

							if (station.equals(sourceLower)) {
								printStations = true; // start printing from source
							}

							if (printStations) {
								System.out.println("station " + entry.getKey() + " time: " + entry.getValue());
							}

							if (station.equals(destLower)) {
								break; // stop printing at destination
							}
						}

						index++;

					}
					System.out.println("Select a train by typing 1,2,3...");
					trainSelectedForBooking = trains.get(sc.nextInt());
					break;

				case 5:
					System.out.println("Select a seat out ofthese seats");
					List<List<Integer>> seats = userBookingService.fetchSeats(trainSelectedForBooking);
					for (List<Integer> row : seats) {
						for (Integer val : row) {
							System.out.print(val + " ");
						}
						System.out.println();
					}
					System.out.println("Select the seat by typing the row and column");
					System.out.println("Enter the row");
					int row = sc.nextInt();
					System.out.println("Enter the column");
					int col = sc.nextInt();
					System.out.println("Booking your seat");
					Boolean booked = userBookingService.bookTrainSeat(trainSelectedForBooking, row, col);
					if (booked.equals(Boolean.TRUE)) {
						System.out.println("Booked! Enjoy your Journey");
						String ticketId = UUID.randomUUID().toString();
                        System.out.println("Your Ticket ID: " + ticketId);
						System.out.println("hello");
						userBookingService.addTicket(ticketId, userId, source, dest, dateOfTravel, trainSelectedForBooking);


						
					} else {
						System.out.println("Can't book this Seat");
					}
					break;

				case 6:
					System.out.println("Cancelling your Booking");
					if (userBookingService.cancelBooking(trainSelectedForBooking)) {
						System.out.println("Cancelled Successfully");
					} else {
						System.out.println("Can't Cancel your Booking");
					}
					break;

				default:
					break;

			}

		}

		sc.close();
	}

}
