/**
 * Create HTTP request, send request to Backend, receive HTTP response,
 * then update DOM
 */

/**
 * Handle request about getting customer by customer ID or account number
 *
 * @type {HTMLElement}
 */

const customerForm = document.getElementById("customerForm");

//Listen to a "submit" event on element "customerForm"
customerForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    //Take input account number from user
    const customerId =
        document.getElementById("customerIdToRequestCustomer").value.trim();
    const accountNumber =
        document.getElementById("accountNumberToRequestCustomer").value.trim();

    //Prepare an HTTP request & send it to host's URL
    let url;

    if(customerId && !accountNumber){
        url = `http://localhost:8080/api/customer?action=searchById&customerId=${encodeURIComponent(customerId)}`;
    } else if(!customerId && accountNumber){
        url = `http://localhost:8080/api/customer?action=searchByAccount&accountNumber=${encodeURIComponent(accountNumber)}`;
    } else if(customerId && accountNumber){
        alert("Enter customer ID or account number");
    } else{
        alert("Enter one search criterion");
    }

    const customerResponse = await fetch(url, {
        method: "GET"
    });

    //Read response's body & convert data to an object
    const result = await customerResponse.json();
    console.log(result);

    //Update DOM
    const resultElement = document.getElementById("customerResult");

    resultElement.innerHTML = "";

    if (!result.success) {
        resultElement.textContent = result.message;
    } else {
        resultElement.textContent = result.message;
        let tableHTML = `
        <table class="table table-bordered table-striped mt-3">
            <thead>
                <tr>
                    <th>Customer ID</th>
                    <th>Name</th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td>${result.customer.customerId}</td>
                    <td>${result.customer.name}</td>
                </tr>
            </tbody>
        </table>
        `;
        resultElement.innerHTML += tableHTML;
    }

});

/**
 * Handle request about adding new customer by customer ID and customer's name
 *
 * @type {HTMLElement}
 */

const customerCreationForm = document.getElementById("customerCreationForm");

customerCreationForm.addEventListener("submit", async function(event){
    event.preventDefault();

    const customerId =
        document.getElementById("customerIdToAddCustomer").value.trim();
    const customerName =
        document.getElementById("customerNameToAddCustomer").value.trim();

    const url = `http://localhost:8080/api/customer?action=create&customerId=`+
        `${encodeURIComponent(customerId)}&customerName=${encodeURIComponent(customerName)}`;

    const customerCreationResponse = await fetch(url, {
            method: "POST"
        });

    const result = await customerCreationResponse.json();

    const resultElement = document.getElementById("customerCreationResult");
    resultElement.textContent = result.message;

})

/**
 * Reset modal after close it
 *
 * @type {HTMLElement}
 */

const customerModal = document.getElementById("customerModal");

customerModal.addEventListener("hidden.bs.modal", function () {
    customerForm.reset();
    document.getElementById("customerResult").textContent = "";

});

const customerCreationModal = document.getElementById("customerCreationModal");

customerCreationModal.addEventListener("hidden.bs.modal", function () {
    customerCreationForm.reset();
    document.getElementById("customerCreationResult").textContent = "";

});