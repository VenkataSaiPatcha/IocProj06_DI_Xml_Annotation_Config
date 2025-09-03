package com.sai.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.sai.sbean.FindingDayOnWeek;

public class MainClass 
{
	public static void main(String[] args) 
	{
		FileSystemXmlApplicationContext fs = new 
		FileSystemXmlApplicationContext("D:/Spring&SpringBootPrograms/IocProj06_DI_Xml_Annotation_Config/src/com/sai/config/applicationContext.xml");
				
			FindingDayOnWeek fw = (FindingDayOnWeek) fs.getBean("fw");
			try
			{
				 String str=fw.showCurrentDayOnWeek();
				 System.out.println(str);
			}
			catch (Exception e) 
			{
				e.printStackTrace();
			}
			fs.close();
	}

}
