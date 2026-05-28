let container = document.getElementById('container')

toggle = () => {
	container.classList.toggle('sign-in')
	container.classList.toggle('sign-up')
}

setTimeout(() => {
	container.classList.add('sign-in')
}, 200)

// SIGNUP
async function signup() {

	const name = document.getElementById("signupName").value
	const email = document.getElementById("signupEmail").value
	const password = document.getElementById("signupPassword").value

	const userData = {
		name: name,
		email: email,
		password: password
	}

	try {

		const response = await fetch("http://localhost:8080/api/users/signup", {

			method: "POST",

			headers: {
				"Content-Type": "application/json"
			},

			body: JSON.stringify(userData)
		})

		if (response.ok) {

			alert("Signup successful!")

			toggle()

		} else {

			alert("Signup failed")
		}

	} catch (error) {

		console.log(error)
		alert("Error connecting to server")
	}
}



// LOGIN
async function login() {

	const email = document.getElementById("loginEmail").value
	const password = document.getElementById("loginPassword").value

	const loginData = {
		email: email,
		password: password
	}

	try {

		const response = await fetch("http://localhost:8080/api/users/login", {

			method: "POST",

			headers: {
				"Content-Type": "application/json"
			},

			body: JSON.stringify(loginData)
		})

		const message = await response.text()

		alert(message)

		if (message === "Login successful") {

			window.location.href = "/dashboard.html"
		}

	} catch (error) {

		console.log(error)
		alert("Server error")
	}
}