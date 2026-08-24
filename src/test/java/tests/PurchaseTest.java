package tests;

import TestComponents.BaseTest;
import org.testng.annotations.Test;

import java.io.IOException;

public class PurchaseTest extends BaseTest {

    @Test
    public void submitOrder() throws IOException {
        launchApp();
    }

}
