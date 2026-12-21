/**
 * Create HTTP request, send request to Backend, receive HTTP response,
 * then update DOM
 */

/**
 * Handle transaction history request
 *
 * @type {HTMLElement}
 */

const historyForm = document.getElementById("historyForm");

historyForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    const customerId =
        document.getElementById("customerIdToRequestTransactionHistories").value;

    const accountNumber =
        document.getElementById("accountNumberToRequestTransactionHistories").value;

    const transactionHistoriesRequest = {
        customerId: customerId,
        accountNumber: accountNumber
    };

    let url;

    if(customerId && !accountNumber){
        url = `http://localhost:8080/api/transactions?action=getTransactionByCustomerId`+
            `&customerId=${encodeURIComponent(transactionHistoriesRequest.customerId)}`;
    } else if(!customerId && accountNumber){
        url = `http://localhost:8080/api/transactions?action=getTransactionByAccountNumber`+
            `&accountNumber=${encodeURIComponent(transactionHistoriesRequest.accountNumber)}`;
    } else if(customerId && accountNumber){
        alert("Enter customer ID or account number");
    } else{
        alert("Enter one search criterion");
    }

    const responseTransactionHistoriesRequest = await fetch(url, {
        method: "GET"
    });

    const result = await responseTransactionHistoriesRequest.json();

    const resultElement = document.getElementById("transactionHistoriesResult");

    resultElement.innerHTML = "";

    if (!result.success) {
        resultElement.textContent = result.message;
    } else {
        resultElement.textContent = result.message;
        console.log(result);
        let tableHTML = `
        <table class="table table-bordered table-striped mt-3">
            <thead>
                <tr>
                    <th>Transaction ID</th>
                    <th>Type</th>
                    <th>Account Source</th>
                    <th>Account Destination</th>
                    <th>Amount</th>
                    <th>Status</th>
                    <th>Time</th>
                </tr>
            </thead>
            <tbody>
        `;

        result.transactions.forEach(t => {
            tableHTML += `
                <tr>
                  <td>${t.id_trans}</td>
                  <td>${t.type_trans}</td>
                  <td>${t.acc_source}</td>
                  <td>${t.acc_receive}</td>
                  <td>${t.amount}</td>
                  <td>${t.status}</td>
                  <td>${t.time}</td>
                </tr>
            `;
        });

        tableHTML += `
            </tbody>
        </table>
        `;

        resultElement.innerHTML = tableHTML;
    }

});

/**
 * Reset modal after close it
 *
 * @type {HTMLElement}
 */

const historyModal = document.getElementById("historyModal");

historyModal.addEventListener("hidden.bs.modal", function () {
    historyForm.reset();
    document.getElementById("transactionHistoriesResult").textContent = "";

});