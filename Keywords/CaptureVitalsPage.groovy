import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class CaptureVitalsPage {

	@Keyword
	def inputHeight(String height) {
		WebUI.setText(findTestObject('Capture Vitals/Input Height'), height)
		WebUI.click(findTestObject('Capture Vitals/Next Button'))
	}

	@Keyword
	def inputWeight(String weight) {
		WebUI.setText(findTestObject('Capture Vitals/Input Weight'), weight)
		WebUI.click(findTestObject('Capture Vitals/Next Button'))
	}

	@Keyword
	def VerifyBMI() {
		WebUI.verifyElementPresent(findTestObject('Capture Vitals/Verify Calculated BMI'), 3)
		WebUI.click(findTestObject('Capture Vitals/Next Button'))
	}
	
	@Keyword
	def inputtemperature(String temperature) {
		WebUI.setText(findTestObject('Capture Vitals/Input_Temperature'), temperature)
		WebUI.click(findTestObject('Capture Vitals/Next Button'))
	}
	
	@Keyword
	def inputpulse(String pulse) {
		WebUI.setText(findTestObject('Capture Vitals/Input_Pulse'), pulse)

		WebUI.click(findTestObject('Capture Vitals/Next Button'))
	}
	
	@Keyword
	def inputrespiratoryrate(String respiratoryrate) {
		WebUI.setText(findTestObject('Capture Vitals/Input_Respiratory rate'), respiratoryrate)
		WebUI.click(findTestObject('Capture Vitals/Next Button'))
	}
	
	@Keyword
	def inputarteri(String arterialbloodoxygensaturation) {
		WebUI.setText(findTestObject('Capture Vitals/Input_Arterial blood oxygen'), arterialbloodoxygensaturation)

		WebUI.click(findTestObject('Capture Vitals/Next Button'))
	}
	
	@Keyword
	def inputBloodPressure(String bloodpressuresystolic, String bloodpressurediastolic) {
		WebUI.setText(findTestObject('Capture Vitals/Input_Blood Pressure_systolic'), bloodpressuresystolic)

		WebUI.setText(findTestObject('Capture Vitals/input_Blood Pressure diastolic'), bloodpressurediastolic)

		WebUI.click(findTestObject('Capture Vitals/Next Button'))
	}
	
}
