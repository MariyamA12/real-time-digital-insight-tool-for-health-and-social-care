document.addEventListener('DOMContentLoaded', () => {
    const viewPlacementsBtn = document.getElementById('view-placements');
    const placementsList = document.getElementById('placements-list');

    if (viewPlacementsBtn) {
        viewPlacementsBtn.addEventListener('click', () => {
            // For now, we'll simulate placements being available. In a real scenario, you'd fetch this data from a server.
            const placements = [
                { id: 1, location: 'Cardiff', type: 'Care Provider' },
                { id: 2, location: 'Swansea', type: 'Nursing Care' }
            ];

            let placementHTML = '<h3>Available Placements:</h3>';
            placements.forEach(placement => {
                placementHTML += `
                    <div>
                        <h4>Placement #${placement.id}</h4>
                        <p>Location: ${placement.location}</p>
                        <p>Type: ${placement.type}</p>
                    </div>
                `;
            });

            placementsList.innerHTML = placementHTML;
        });
    }
});
