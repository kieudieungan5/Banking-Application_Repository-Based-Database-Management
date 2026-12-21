/**
* Create HTTP request, send request to Backend, receive HTTP response,
* then update DOM
*/

/**
 * Handle transfer request
 *
 * @type {HTMLElement}
 */
const transferForm = document.getElementById("transferForm");

//Listen to a "submit" event on element "transferForm"
transferForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    //Take input from user & create object contains request data
    const transferCustomerId =
        document.getElementById("transferCustomerId").value;
    const transferAccountSource =
        document.getElementById("transferAccountSource").value;
    const transferAccountDestination =
        document.getElementById("transferAccountDestination").value;
    const transferAmount =
        document.getElementById("transferAmount").value;

    const transferRequest = {
        customerId: transferCustomerId,
        accountSource: transferAccountSource,
        accountDestination: transferAccountDestination,
        amount: transferAmount
    };

    //Prepare an HTTP request & send it to host's URL
    const jSonDataTransferRequest = JSON.stringify(transferRequest);
    const responseTransferRequest = await fetch(
        "http://localhost:8080/api/transactions/transfer", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: jSonDataTransferRequest
    });

    //Read response's body & convert data to an object
    const resultTransferRequest = await responseTransferRequest.json();

    //Update DOM
    document.getElementById("transferResult").textContent = resultTransferRequest.message;

});

/**
 * Reset modal after close it
 *
 * @type {HTMLElement}
 */
const transferModal = document.getElementById("transferModal");

transferModal.addEventListener("hidden.bs.modal", function () {

    transferForm.reset();

    document.getElementById("transferResult").textContent = "";

});


