async function analyze() {

    const url = document.getElementById("url").value.trim();
    const result = document.getElementById("result");

    if (url === "") {

        alert("Please enter a URL.");
        return;
    }

    result.innerHTML = "<h2>Analyzing...</h2>";

    try {

        const response = await fetch("/api/analyze", {

            method: "POST",

            headers: {

                "Content-Type":"application/json"

            },

            body: JSON.stringify({

                url:url

            })

        });

        const data = await response.json();

        if(!response.ok){

            result.innerHTML =

            `<div class="meta">

                <h2>Error</h2>

                <p>${data.message}</p>

            </div>`;

            return;
        }

        result.innerHTML =

        `<div class="grid">

            <div class="card">
                <h3>Status</h3>
                <p>${data.status}</p>
            </div>

            <div class="card">
                <h3>Response Time</h3>
                <p>${data.responseTime} ms</p>
            </div>

            <div class="card">
                <h3>H1 Count</h3>
                <p>${data.h1Count}</p>
            </div>

            <div class="card">
                <h3>Images Without Alt</h3>
                <p>${data.imagesWithoutAlt}</p>
            </div>

            <div class="card">
                <h3>Word Count</h3>
                <p>${data.wordCount}</p>
            </div>

        </div>

        <div class="meta">

            <h2>${data.title}</h2>

            <br>

            <strong>Meta Description</strong>

            <p>${data.metaDescription}</p>

        </div>`;

    }

    catch(error){

        result.innerHTML =

        `<div class="meta">

            <h2>Error</h2>

            <p>${error.message}</p>

        </div>`;
    }
}