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

public class RegisterPatient {
	
	@Keyword
	def inputtanggal(String date, String month, String year) {
	
		WebUI.setText(findTestObject('Global Patient Record/Bday Field'), date)
	
		WebUI.selectOptionByLabel(findTestObject('Global Patient Record/Month'), month, false)
	
		WebUI.setText(findTestObject('Global Patient Record/year'), year)
	
		WebUI.click(findTestObject('Global Patient Record/Next Button'))
	}
	
	@Keyword
	def selectgender(String gender) {
		
		WebUI.selectOptionByValue(findTestObject('Object Repository/Register a Patient/selectgender'), gender, true)
	
		WebUI.click(findTestObject('Global Patient Record/Next Button'))
	}
	
	@Keyword
	def inputnama(String namadepan, String namatengah, String namabelakang) {
	
	WebUI.setText(findTestObject('Register a Patient/input nama depan'), namadepan)
	
	WebUI.setText(findTestObject('Register a Patient/input nama tengah'), namatengah)
	
	WebUI.setText(findTestObject('Register a Patient/input nama belakang'), namabelakang)
	
	WebUI.click(findTestObject('Global Patient Record/Next Button'))
	}
	
	
	@Keyword
	def inputaddress(String address1, String address2, String city, String state, String country, String postalcode) {
	
	WebUI.setText(findTestObject('Register a Patient/Input Address1'), address1)
	
	WebUI.setText(findTestObject('Register a Patient/Input Address2'), address2)
	
	WebUI.setText(findTestObject('Register a Patient/Input City'), city)
	
	WebUI.setText(findTestObject('Register a Patient/input state'), state)
	
	WebUI.setText(findTestObject('Register a Patient/Input Country'), country)
	
	WebUI.setText(findTestObject('Register a Patient/Input Postal Code'), postalcode)
	
	WebUI.click(findTestObject('Global Patient Record/Next Button'))
	}
	
	@Keyword
	def inputphonenumber(String phone) {
	
	WebUI.setText(findTestObject('Register a Patient/input phone number'), phone)
	
	WebUI.click(findTestObject('Global Patient Record/Next Button'))
	}
	
	@Keyword
	def inputrelationship(String relation, String personname) {
	
	WebUI.selectOptionByLabel(findTestObject('Object Repository/Register a Patient/select relationship type'), relation, true)
	
	WebUI.setText(findTestObject('Object Repository/Register a Patient/input person name'), personname)
	
	WebUI.click(findTestObject('Global Patient Record/Next Button'))
	}
	


}
