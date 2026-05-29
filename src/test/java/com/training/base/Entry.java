package com.training.base;

import com.salesforce.oauth.SalesforceAuth;
import com.training.utils.ConfigReader;
import com.training.utils.Constants;

import java.io.IOException;

public class Entry {
    public static void main(String[] args) throws IOException {

        String cKey = ConfigReader.read(Constants.CONFIG_FILE_PATH,"sf_cKey");
        String cSec = ConfigReader.read(Constants.CONFIG_FILE_PATH,"sf_cSecret");

        SalesforceAuth auth = new SalesforceAuth(cKey, cSec,false);
        System.out.println(auth.start());
    }
}
