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

WebUI.openBrowser('https://demoqa.com/automation-practice-form')

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Forms/input_first name_locator'), firstName)

WebUI.setText(findTestObject('Forms/input_last name_locator'), lastName)

WebUI.setText(findTestObject('Forms/input_email_locator'), email)

WebUI.click(findTestObject('Forms/div_Male'))

WebUI.setText(findTestObject('Forms/input_mobile number_locator'), mobile)

WebUI.click(findTestObject('Forms/input_Date of Birth_locator'))

WebUI.click(findTestObject('Forms/select_year'))

WebUI.click(findTestObject('Forms/item_2000_locator'))

WebUI.click(findTestObject('Forms/item_month_locator'))

WebUI.click(findTestObject('Forms/item_february_locator'))

WebUI.click(findTestObject('Forms/div_29'))

WebUI.setText(findTestObject('Forms/input_subject_locator'), 'Arts')

WebUI.waitForElementVisible(findTestObject('Forms/div_Arts'), 3)

WebUI.click(findTestObject('Forms/div_Arts'))

WebUI.click(findTestObject('Forms/div_Sports'))

WebUI.uploadFile(findTestObject('Forms/input_picture_locator'), picture)

WebUI.setText(findTestObject('Forms/input_address_locator'), 'Jalan Pahlawan, No.45')

WebUI.click(findTestObject('Forms/div_Select State'))

WebUI.click(findTestObject('Forms/div_NCR'))

WebUI.click(findTestObject('Forms/div_Select City'))

WebUI.click(findTestObject('Forms/div_Noida'))

WebUI.click(findTestObject('Forms/button_Submit'))

WebUI.verifyElementText(findTestObject('Forms/text_submit success_locator'), 'Thanks for submitting the form')

// ==================== ASSERTION ====================
if (expected == 'Success') {
    verifyElementVisible(findTestObject('Object Repository/Forms/modal_Success'), FailureHandling.STOP_ON_FAILURE)

    KeywordUtil.markPassed('TC berhasil: Form berhasil disubmit')
} else if (expected.contains('Email')) {
    verifyElementHasClass(findTestObject('Object Repository/Forms/input_email'), 'is-invalid')

    KeywordUtil.markPassed('TC berhasil: Email tidak valid terdeteksi')
} else if (expected.contains('Mobile')) {
    verifyElementHasClass(findTestObject('Object Repository/Forms/input_mobile'), 'is-invalid')

    KeywordUtil.markPassed('TC berhasil: Mobile tidak valid terdeteksi')
} else if (expected.contains('FirstName')) {
    verifyElementHasClass(findTestObject('Object Repository/Forms/input_firstName'), 'is-invalid')

    KeywordUtil.markPassed('TC berhasil: First Name kosong terdeteksi')
}

closeBrowser()

