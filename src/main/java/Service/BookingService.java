package Service;


import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
public class BookingService {

    String RoomNumber;
    String startHour;
    String durationHours;
    String Bookingid;
    int bookingDate;

@Email(message = "Please enter a Vaild Email")
    private String studentEmail;

@bookingDate(message = "Please enter booking dates" )
    private String BookingDate;






}
