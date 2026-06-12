window.onload = () => {
    loadSubscriptions();
}
async function loadSubscriptions() {

    const response =
        await fetch("http://localhost:8080/api/subscriptions");

    const data =
        await response.json();

    displaySubscriptions(data);
}
function displaySubscriptions(subscriptions) {

    const container =
        document.getElementById("subscriptionContainer");

    container.innerHTML = "";

    subscriptions.forEach(sub => {

        container.innerHTML += `

            <div class="card">

                <h3>${sub.name}</h3>

                <p>₹${sub.cost}</p>

                <p>${sub.category}</p>

                <p>${sub.billingCycle}</p>

                <button onclick="deleteSubscription(${sub.id})">
                    Delete
                </button>

            </div>

        `;
    });
}
async function addSubscription() {

    const subscription = {

        name:
            document.getElementById("name").value,

        cost:
            document.getElementById("cost").value,

        billingCycle:
            document.getElementById("billingCycle").value,

        nextBillingDate:
            document.getElementById("billingDate").value,

        category:
            document.getElementById("category").value
    };

    await fetch(
        "http://localhost:8080/api/subscriptions",
        {
            method:"POST",

            headers:{
                "Content-Type":"application/json"
            },

            body: JSON.stringify(subscription)
        }
    );

    loadSubscriptions();
}
async function deleteSubscription(id){

    await fetch(
        `http://localhost:8080/api/subscriptions/${id}`,
        {
            method:"DELETE"
        }
    );

    loadSubscriptions();
}
