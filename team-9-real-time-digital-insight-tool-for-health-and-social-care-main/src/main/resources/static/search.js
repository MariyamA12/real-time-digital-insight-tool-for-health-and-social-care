function showPopup(link) {
    const card = link.closest('.result-card');
    const name = card.querySelector('h4')?.innerText;
    const phone = card.querySelector('#spanPhone')?.innerText;
    const address = card.querySelector('#spanAddress')?.innerText;
    const postcode = card.querySelector('#spanPostcode')?.innerText;

    document.getElementById('popup-name').innerText = name || 'N/A';
    document.getElementById('popup-phone').innerText = phone || 'N/A';
    document.getElementById('popup-address').innerText = address || 'N/A';
    document.getElementById('popup-postcode').innerText = postcode || 'N/A';

    const facilities = card.querySelectorAll('ul li');
    const popupFacilities = document.getElementById('popup-facilities');
    popupFacilities.innerHTML = '';
    facilities.forEach(facility => {
        const li = document.createElement('li');
        li.innerText = facility.innerText;
        popupFacilities.appendChild(li);
    });

    document.getElementById('popup').style.display = 'block';
    document.getElementById('overlay').style.display = 'block';
}
function closePopup() {
    document.getElementById('popup').style.display = 'none';
    document.getElementById('overlay').style.display = 'none';
}

