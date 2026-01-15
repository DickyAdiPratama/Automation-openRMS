import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement

WebUI.click(findTestObject('Capture Vitals/Button Capture Vitals'))

WebUI.setText(findTestObject('Capture Vitals/Search'), name)

WebUI.delay(3)

String cVitalName = WebUI.getText(findTestObject('Object Repository/Capture Vitals/Verify Name'))

WebUI.verifyElementText(findTestObject('Object Repository/Capture Vitals/Verify Name'), cVitalName)

WebUI.click(findTestObject('Object Repository/Capture Vitals/Verify Name'))

WebUI.verifyElementPresent(findTestObject('Capture Vitals/Verify Right Patient'), 3)

WebUI.click(findTestObject('Capture Vitals/Button Yes Record Vitals'))

CustomKeywords.'CaptureVitalsPage.inputHeight'(height)

CustomKeywords.'CaptureVitalsPage.inputWeight'(weight)

CustomKeywords.'CaptureVitalsPage.VerifyBMI'()

CustomKeywords.'CaptureVitalsPage.inputtemperature'(temperature)

CustomKeywords.'CaptureVitalsPage.inputpulse'(pulse)

CustomKeywords.'CaptureVitalsPage.inputrespiratoryrate'(respiratoryrate)

	WebUI.setText(findTestObject('Capture Vitals/Input_Blood Pressure_systolic'), bloodpressuresystolic)
	
	WebUI.setText(findTestObject('Capture Vitals/input_Blood Pressure diastolic'), bloodpressurediastolic)

	WebUI.click(findTestObject('Capture Vitals/Next Button'))
	
	WebUI.verifyElementPresent(findTestObject('Capture Vitals/Verify Diastolic'), 3)
	
	String VDiastolic = WebUI.getText(findTestObject('Capture Vitals/Verify Diastolic'))
	
	println(VDiastolic)
	
	WebUI.verifyElementText(findTestObject('Capture Vitals/Verify Diastolic'), VDiastolic)
	
	WebUI.click(findTestObject('Global Patient Record/Button Home'))
	

