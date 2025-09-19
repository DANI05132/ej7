const readline = require("readline");

const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout,
});

function burbuja(arr) {
  for (let i = 0; i < arr.length - 1; i++) {
    for (let j = 0; j < arr.length - 1 - i; j++) {
      if (arr[j] > arr[j + 1]) {
        let temp = arr[j];
        arr[j] = arr[j + 1];
        arr[j + 1] = temp;
      }
    }
  }
  return arr;
}

let numeros = [];
let n = 0;
let contador = 0;

rl.question("¿Cuántos números deseas ordenar? ", (respuesta) => {
  n = parseInt(respuesta);
  pedirNumero();
});

function pedirNumero() {
  if (contador < n) {
    rl.question(`Número ${contador + 1}: `, (num) => {
      numeros.push(parseInt(num));
      contador++;
      pedirNumero();
    });
  } else {
    console.log("\nArreglo original:");
    console.log(numeros.join(" "));

    let ordenado = burbuja(numeros);

    console.log("\nArreglo ordenado:");
    console.log(ordenado.join(" "));
    rl.close();
  }
}
