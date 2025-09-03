package com.sai.sbean;

import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("fw")
public class FindingDayOnWeek 
{
	private LocalDate date;
	
	@Autowired
	public void setDate(LocalDate date)
	{
		this.date=date;
	}
	public String showCurrentDayOnWeek()
	{
		DayOfWeek week=date.getDayOfWeek();
		if(week==DayOfWeek.MONDAY || week==DayOfWeek.TUESDAY || week==DayOfWeek.WEDNESDAY
			||	week==DayOfWeek.THURSDAY || week==DayOfWeek.FRIDAY)
		return "Weekday";
		else
		return "Weekend";
			
	}
}
