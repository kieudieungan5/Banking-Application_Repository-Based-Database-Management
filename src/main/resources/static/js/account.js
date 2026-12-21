/**
 * Create HTTP request, send request to Backend, receive HTTP response,
 * then update DOM
 */

/**
 * Handle request about getting accounts by customer ID or account number
 *
 * @type {HTMLElement}
 */
const accountForm = document.getElementById("accountForm");

//Listen to a "submit" event on element "accountForm"
accountForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    //Take input from user
    const customerId =
        document.getElementById("customerIdToRequestAccount").value.trim();
    const accountNumber =
        document.getElementById("accountNumberToRequestAccount").value.trim();

    //Prepare an HTTP request & send it to host's URL
    let url;

    if(customerId && !accountNumber){
        url = `http://localhost:8080/api/accounts?action=searchByCustomerId&customerId=${encodeURIComponent(customerId)}`;
    } else if(!customerId && accountNumber){
        url = `http://localhost:8080/api/accounts?action=searchByAccountNumber&accountNumber=${encodeURIComponent(accountNumber)}`;
    } else if(customerId && accountNumber){
        alert("Enter customer ID or account number");
    } else{
        alert("Enter one search criterion");
    }

    const accountResponse = await fetch(url, {
        method: "GET"
    });

    //Read response's body & convert data to an object
    const result = await accountResponse.json();

    //Update DOM
    const resultElement = document.getElementById("accountsResult");

    resultElement.innerHTML = "";

    if (!result.success) {
        resultElement.textContent = result.message;
    } else if (result.accounts.length === 0) {
        resultElement.textContent = result.message;
    } else {
        resultElement.textContent = result.message;
        let tableHTML = `
        <table class="table table-bordered table-striped mt-3">
            <thead>
                <tr>
                    <th>ID Customer</th>
                    <th>Number Account</th>
                    <th>Balance</th>
                </tr>
            </thead>
            <tbody>
        `;

        result.accounts.forEach(a => {
            tableHTML += `
                <tr>
                    <td>${a.customerId}</td>
                    <td>${a.accountNumber}</td>
                    <td>${a.balance}</td>
                </tr>
            `;
        });

        tableHTML += `
            </tbody>
        </table>
        `;

        resultElement.innerHTML += tableHTML;

    }

});

/**
 * Handle request about creating new account by customer ID & account number
 *
 * @type {HTMLElement}
 */
const accountCreationForm = document.getElementById("accountCreationForm");

//Listen to a "submit" event on element "accountCreationForm"
accountCreationForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    //Take input from user
    const customerId =
        document.getElementById("customerIdToCreateAccount").value.trim();

    const accountNumber =
        document.getElementById("accountNumberToCreateAccount").value.trim();

    //Prepare an HTTP request & send it to host's URL
    const url = `http://localhost:8080/api/accounts?action=create&accountNumber=`+
        `${encodeURIComponent(accountNumber)}&customerId=${encodeURIComponent(customerId)}`;

    const accountCreationResponse = await fetch(url, {
        method: "POST"
    });

    //Read response's body & convert data to an object
    const result = await accountCreationResponse.json();

    //Update DOM
    const resultElement = document.getElementById("accountCreationResult");
    resultElement.textContent = result.message;

});

/**
 * Reset modal after close it
 *
 * @type {HTMLElement}
 */

const accountModal = document.getElementById("accountModal");

accountModal.addEventListener("hidden.bs.modal", function () {
    accountForm.reset();
    document.getElementById("accountCreationResult").textContent = "";
});

const accountCreationModal = document.getElementById("accountCreationModal");

accountCreationModal.addEventListener("hidden.bs.modal", function () {
    accountCreationForm.reset();
    document.getElementById("customerCreationResult").textContent = "";
});