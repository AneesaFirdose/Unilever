package com.crm.unileaver.Practice;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Date {
 public class DATE{
	 public void main(String[]args) {
		 Calendar cal=Calendar.getInstance();
		 Date d=cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-YYY hh-mm-ss") ;
		String Value=sdf.format(d);
		System.out.println(Value);
		 
	 }
 }
}
