package Listeners;

import Utilities.Utility;
import Utilities.UtilityLogs;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;

import static DriverFactory.DriverFactory.getDriver;

public class IInvokedListener implements IInvokedMethodListener
{
    public void afterInvocation(IInvokedMethod method, ITestResult testResult)
    {
        if(testResult.getStatus() == ITestResult.FAILURE)
        {
            UtilityLogs.info("Test Case " + testResult.getName() + " Failed");
            Utility.takingScreenShots(getDriver(),testResult.getName());
//            Utility.takingFullScreenShots(getDriver(),new P02HomePage(getDriver()).getCartLocator());
        }
    }
}
