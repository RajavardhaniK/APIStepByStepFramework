package api.utilites;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	
	
@DataProvider(name="Data")	
public String[][] getAllData() throws Exception
{
	String path = System.getProperty("user.dir")+"\\testData\\userData.xlsx";
	ExcelUtility excelUtility = new ExcelUtility(path);	
	int rowcount = excelUtility.getRowCount("Sheet1");
	int columncount= excelUtility.getCellCount("Sheet1", 1);

	String[][] apidata= new String[rowcount][columncount];
	
	for (int i =1;i<=rowcount;i++)
		for (int j=0;j<columncount;j++)
		{
			apidata[i-1][j]=excelUtility.getCellData("Sheet1", i, j);
			System.out.println(" i, j, apidata" + i+ j+ apidata.toString());

		}
	
	return apidata;
	
}


@DataProvider(name = "UserNames")
public String[] getUserNames() throws Exception {
    String path = System.getProperty("user.dir") + "\\testData\\userData.xlsx";
	ExcelUtility excelUtility = new ExcelUtility(path);
    int rowcount = excelUtility.getRowCount("Sheet1");

    String apidata[] = new String[rowcount];

    for (int i = 1; i <= rowcount; i++) {
        apidata[i - 1] = excelUtility.getCellData("Sheet1", i, 1);
    }

    return apidata;
}

}
