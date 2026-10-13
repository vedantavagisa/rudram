/**
 * Find the button using its ID.
 * Find the output element using its ID.
 * Register a click listener on the button.
 * When clicked, request /api/ping using fetch().
 * Read the JSON response.
 * Display the response in the output element.
 */
let output = document.getElementById("output");
let pingButton = document.getElementById("pingButton");
pingButton.addEventListener("click", async function () {
   try {
       let response = await fetch("/api/ping");
       if (response.ok) {
           let data = await response.json();
           output.textContent = data.message;
       } else {
           throw new Error ("the endpoint returned an error");
       }
   } catch (e) {
       output.textContent = "error";
   }
});
