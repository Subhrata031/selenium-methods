package Takescreenshotmethod;

import java.time.LocalDateTime;

public class ToLearn_LocalDateTimeConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String Time = LocalDateTime.now().toString().replace(":", "_");
		System.out.println(Time);

	}

}
