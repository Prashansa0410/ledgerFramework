package config;

import models.ExpectedLedger;
import models.ValidationScenario;

//Read the Json input testcase which has TxnID,status , expected fee, sceanio and amount
public class ScenarioLoader {

    public ValidationScenario loadScenario(String filePath){
        System.out.println("Load the file");

        //Read logic excel /json parser
        ExpectedLedger expected = new ExpectedLedger("COMPLETED",200.0);

        //construction for validation scenario
        return new ValidationScenario("TXn_111","UPI",400,expected);

    }
}
