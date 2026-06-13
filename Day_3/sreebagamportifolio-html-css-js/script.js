function toggleTheme() {

    document.body.classList.toggle("dark");

    let button = document.getElementById("themeBtn");

    if(document.body.classList.contains("dark")) {
        button.textContent = "Light Mode";
    } else {
        button.textContent = "Dark Mode";
    }

}