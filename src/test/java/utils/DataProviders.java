
package utils;

import org.testng.annotations.DataProvider;

	public class DataProviders 
	{
	    @DataProvider(name = "flightData")
	    
	    public Object[][] getFlightData() 
	    {
	    	try 
	    	{

	        ExcelUtils.openExcel("src/test/resources/testdata1.xlsx", "FlightsData");

	        Object[][] data = ExcelUtils.getSheetData();

	        ExcelUtils.closeExcel();

	        return data;
	    	}
	    	catch (Exception e) 
	    	{
	            e.printStackTrace();
	            throw new RuntimeException("Failed to read test data from Excel");
	        } 
	    	finally
	    	{
	            //Always close file (even if test fails)
	            ExcelUtils.closeExcel();
	        }
	    }
	}


