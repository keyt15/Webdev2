var apiUrl = 'http://localhost:9090/api';

//invoke the method
fetchCars();

function fetchCars(){
    fetch('${apiUrl}/cars')
        .then(res => res.json())
        .then(cars => {
            const tbody = document.getElementById("carTableBody");
            tbody.innerHTML = " ";
            cars.forEach(car => {
                var counter = 0;
                tbody.innerHTML +=
                    <tr class="text-center">
                        <td class="p-2 border">${++counter}</td>
                        <td class="p-2 border">${car.make}</td>
                        <td class="p-2 border">${car.model}</td>
                        <td class="p-2 border">
                            <button onClick="deleteCar (${car.id})" class="rounded bg"
                        </td>

                        <tr>

                        </tr>


            })
        })
}