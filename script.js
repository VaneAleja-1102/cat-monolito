const factsContainer = document.getElementById('factsContainer');
const newFactBtn = document.getElementById('newFactBtn');
const historyContainer = document.getElementById('historyContainer');

let history = [];

newFactBtn.addEventListener('click', async () => {
    try {
        const res = await fetch('https://catfact.ninja/fact');
        const data = await res.json();
        const fact = data.fact;

        // Animación
        factsContainer.classList.remove('show');
        void factsContainer.offsetWidth; // reinicia animación
        factsContainer.textContent = fact;
        factsContainer.classList.add('show');

        // Guardar en historial
        history.unshift(fact); // agrega al inicio
        updateHistory();

    } catch (err) {
        factsContainer.textContent = 'Error al obtener el dato 😿';
    }
});

function updateHistory() {
    historyContainer.innerHTML = '';
    if(history.length === 0){
        historyContainer.innerHTML = '<p>No hay datos aún.</p>';
    } else {
        history.forEach(f => {
            const p = document.createElement('p');
            p.textContent = `• ${f}`;
            historyContainer.appendChild(p);
        });
    }
}
