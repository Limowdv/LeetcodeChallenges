package TopInterview150;

class MergeSortedArray{
    public void merge (int[] nums1, int m, int[] nums2, int n){

        int i = m-1; //Indice del ultimo elemento valido de nums1
        int j = n-1; //Indice del ultimo elemento valido de nums2
        int k = m + n - 1; //Posicion final del array nums1

        while (j>=0) {  //Mientras queden elementos en nums2 por agregar en nums1

            if(i>=0 && nums1[i] > nums2[j]){    //Si hay indices validos en nums2,
                                                //y el numero en nums1 es mayor al numero en nums2

                nums1[k] = nums1[i];    //Se asigna al ultimo espacio de nums1 el numero 
                                        // ubicado en la ultima casilla con numero valido
                i--; //Se mueve un indice a la izquierda

            } else {
                nums1[k] = nums2[j];
                j--; //Se pasa al siguiente numero de la izq del arreglo nums2
            }

            k--; //Se mueve a una nueva posicion a la izq del arreglo nums1
        }
    }
}