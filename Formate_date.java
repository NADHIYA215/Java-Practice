package date;
import java.time.*;
import java.time.format.*;
public class Formate_date {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd.MMM.yyyy");
		System.out.println(date.format(f));
		
		

	}

}
