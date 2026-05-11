package com.flowlu.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class Javautility {
	public int getRandomNumber() {
		Random random = new Random();
		int randomnumber = random.nextInt(5000);
		return randomnumber;
	}

	public String getSystemdateyyyyddmm() {
		Date dates = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String date = sdf.format(dates);
		return date;
	}

	public String getRequiredDateyyyyddmm(int days) {
		Date dates = new Date();

		SimpleDateFormat sdm = new SimpleDateFormat("yyyy-MM-dd");
		sdm.format(dates);
		//String date=sdm.format(dates);
		
		Calendar cal = sdm.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqdate = sdm.format(cal.getTime());
		return reqdate;
	}

}
