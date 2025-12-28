🧩 Merge Sorted Array (Fusionar arreglos ordenados)
📌 Descripción del problema

Se te dan dos arreglos de enteros nums1 y nums2, ambos ordenados en orden no decreciente, y dos enteros m y n que representan la cantidad de elementos válidos en nums1 y nums2, respectivamente.

Tu tarea es fusionar nums1 y nums2 en un solo arreglo ordenado en orden no decreciente.

⚠️ Importante
El arreglo resultante no debe ser retornado, sino que debe almacenarse directamente en nums1.

Para permitir esto:

nums1 tiene una longitud de m + n

Los primeros m elementos son válidos

Los últimos n elementos son solo espacio de relleno (inicializados en 0) y deben ignorarse

nums2 tiene una longitud de n

Todos sus elementos son válidos

🧪 Ejemplos
🔹 Ejemplo 1

Entrada:

nums1 = [1,2,3,0,0,0], m = 3
nums2 = [2,5,6], n = 3


Salida:

[1,2,2,3,5,6]


Explicación:

Los arreglos que se fusionan son:

nums1 → [1,2,3]

nums2 → [2,5,6]

El resultado final es:

[1,2,2,3,5,6]

🔹 Ejemplo 2

Entrada:

nums1 = [1], m = 1
nums2 = [], n = 0


Salida:

[1]


Explicación:

Se fusiona [1] con un arreglo vacío.
El resultado permanece igual.

🔹 Ejemplo 3

Entrada:

nums1 = [0], m = 0
nums2 = [1], n = 1


Salida:

[1]


Explicación:

nums1 no contiene elementos válidos.
El 0 solo existe para que el resultado pueda almacenarse.

📏 Restricciones

nums1.length == m + n

nums2.length == n

0 ≤ m, n ≤ 200

1 ≤ m + n ≤ 200

-10⁹ ≤ nums1[i], nums2[j] ≤ 10⁹

🚀 Pregunta adicional (Follow-up)

¿Puedes diseñar un algoritmo que funcione en tiempo O(m + n)?

🧠 Pistas conceptuales (no código)

Ambos arreglos ya están ordenados

nums1 tiene espacio extra al final

Es más seguro trabajar desde el final hacia el inicio

El problema se resuelve usando el patrón Two Pointers

## Solucion

En este problema, primero debemos identificar los 3 tipos de elementos necesarios de ambos arrays

- i : Es el numero de indices que albergan un numero valido del array nums1
- j : Lo mismo que i, pero del array nums2
- k : El total de indices del arreglo nums1 (i+j)

Ahora, con estos datos otorgados, vamos a recorrer un ciclo en donde vera fin si ya no hay elementos disponibles de nums2 para agregar en nums1 (j>=0).

En este ciclo hay dos posibilidades:

- Si: Hay elementos disponibles de nums2 por agregar en nums1, y el ultimo numero valido de nums1 (nums1[i]) es mayor al ultimo numero valido de nums2(nums2[j]), entonces el ultimo numero valido de nums1 se guardara en la ultima casilla del mismo arreglo (nums1[k] = nums[i]), y pasariamos a iterar sobre la proxima casilla a la izquierda (i = i-1).

- Si la condicion no se cumple, significa que:

    *El ultimo numero valido de nums2 es mayor o igual a el ultimo numero valido de nums1 (nums2[j]>=nums1[i]), por lo tanto, el valor encontrado en el indice actual de nums2 seria asignado a la ultima casilla de nums1 con la que se este interactuando(nums1[k]=nums2[j])

Al evaluar las condiciones, el valor de k disminuye, lo que significa que la ultima casilla del arreglo nums1 ha sido ocupada, y por lo tanto, nos moveremos a la siguiente de la izquierda para realizar la misma comparacion y asignacion de numeros para su orden ascendente e integracion en un solo arreglo.
