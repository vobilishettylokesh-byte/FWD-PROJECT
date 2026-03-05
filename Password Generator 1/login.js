  document.getElementById("loginForm").addEventListener("submit", function(event) {
    event.preventDefault();
    localStorage.setItem("loggedIn", "true");
    window.location.href = "PasswordGen.html"
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    // Demo credentials (you can change these)
    const demoUser = "admin";
    const demoPass = "1234";

    if (username === demoUser && password === demoPass) {
      // Save login status in localStorage
      localStorage.setItem("loggedIn", "true");
      // Redirect to password generator page
      window.location.href = "PasswordGen.html";
    } else {
      document.getElementById("error").textContent = "Invalid username or password!";
    }
  }); 