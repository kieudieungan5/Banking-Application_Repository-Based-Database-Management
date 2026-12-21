/**
 * Create HTTP request, send request to Backend, receive HTTP response,
 * then update DOM
 */

/**
 * Handle transfer request
 *
 * @type {HTMLElement}
 */
const withdrawalForm = document.getElementById("withdrawalForm");

//Listen to a "submit" event on element "withdrawalForm"
withdrawalForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    //Take input from user & create object contains request data
    const withdrawalCustomerId =
        document.getElementById("withdrawalCustomerId").value;
    const withdrawalAccountSource =
        document.getElementById("withdrawalAccountSource").value;
    const withdrawalAmount =
        document.getElementById("withdrawalAmount").value;

    const withdrawalRequest = {
        customerId: withdrawalCustomerId,
        accountSource: withdrawalAccountSource,
        amount: withdrawalAmount
    };

    //Prepare an HTTP request & send it to host's URL
    const jSonDataWithdrawalRequest = JSON.stringify(withdrawalRequest);

    const responseWithdrawalRequest = await fetch(
        "http://localhost:8080/api/transactions/withdrawal", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: jSonDataWithdrawalRequest
    });

    //Read response's body & convert data to an object
    const resultWithdrawalRequest = await responseWithdrawalRequest.json();

    //Update DOM
    document.getElementById("withdrawalResult").textContent = resultWithdrawalRequest.message;

});

/**
 * Reset modal after close it
 *
 * @type {HTMLElement}
 */
const withdrawalModal = document.getElementById("withdrawalModal");

withdrawalModal.addEventListener("hidden.bs.modal", function () {

    withdrawalForm.reset();

    document.getElementById("withdrawalResult").textContent = "";

});