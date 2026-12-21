/**
 * Create HTTP request, send request to Backend, receive HTTP response,
 * then update DOM
 */

/**
 * Handle deposit request
 *
 * @type {HTMLElement}
 */

const depositForm = document.getElementById("depositForm");

//Listen to a "submit" event on element "depositForm"
depositForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    //Take input from user & create object contains request data
    const depositCustomerId =
        document.getElementById("depositCustomerId").value;
    const depositAccountSource =
        document.getElementById("depositAccountSource").value;
    const depositAmount =
        document.getElementById("depositAmount").value;

    const depositRequest = {
        customerId: depositCustomerId,
        accountSource: depositAccountSource,
        amount: depositAmount
    };

    //Prepare an HTTP request & send it to host's URL
    const jSonDataDepositRequest = JSON.stringify(depositRequest);

    const responseDepositRequest = await fetch(
        "http://localhost:8080/api/transactions/deposit", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: jSonDataDepositRequest
    });

    //Read response's body & convert data to an object
    const resultDepositRequest = await responseDepositRequest.json();

    //Update DOM
    const resultElement = document.getElementById("depositResult");
    resultElement.innerHTML = "";
    resultElement.textContent = resultDepositRequest.message;

});

/**
 * Reset modal after close it
 *
 * @type {HTMLElement}
 */

const depositModal = document.getElementById("depositModal");

depositModal.addEventListener("hidden.bs.modal", function () {

    depositForm.reset();

    document.getElementById("depositResult").textContent = "";

});