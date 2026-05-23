import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

println("START API TEST")

// ==========================
// POST API TEST
// ==========================

def postResponse = WS.sendRequest(
	findTestObject('POST_Create_User')
)

WS.verifyResponseStatusCode(postResponse, 201)

println("POST RESPONSE:")
println(postResponse.getResponseBodyContent())

// ==========================
// GET API TEST
// ==========================

def getResponse = WS.sendRequest(
	findTestObject('GET_User')
)

WS.verifyResponseStatusCode(getResponse, 200)

WS.verifyElementPropertyValue(
	getResponse,
	'id',
	1
)

println("GET RESPONSE:")
println(getResponse.getResponseBodyContent())

println("API TEST SUCCESS")