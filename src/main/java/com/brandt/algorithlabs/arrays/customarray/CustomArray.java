package com.brandt.algorithlabs.arrays.customarray;

/**
 * Implementação manual de um Array dinâmico
 */
public class CustomArray {
    private final int[] data;
    private int size; // quantos elementos válidos existem

    public CustomArray(int capacity) {
        this.data = new int[capacity];
        this.size = 0;
    }

    public int getSize() {
        return size;
    }

    public int retrieve(int index) {
        if(index >= size) {
            throw new IndexOutOfBoundsException("Index fora do limite dos elementos válidos do array!");

        }

        if(index < 0) {
            throw new IndexOutOfBoundsException("Index não deve ser menor que 0!");

        }

        return data[index];
    }

    /**
     * Método que faz a inserção de um elemento em um array com espaço vago
     * Método tem complexidade O(1) pois independente do tamanho do array o novo valor é inserido com apenas uma operação
     * 
     * @param value Valor a ser inserido no array
     * @exception IllegalStateException Caso array já esteja cheio
     */
    public void insert(int value) {
        int arrayLength = data.length;
        if(size >= arrayLength) {
            throw new IllegalStateException("Array cheio");

        }

        data[size] = value;
        size++;
    }


    /**
     * Método que faz inserção de um elemento em uma determinada posição do array
     * Método tem complexidade O(n) pois, em seu pior caso, toda extensao do array deve ser percorrida para executar a operação.
     * @param index Índice em que novo elemento será inserido
     * @param value Valor a ser inserido no array
     * @exception IndexOutOfBoundsException Caso índice escolhido esteja fora dos limites do array
     * @exception IllegalStateException Caso array esteja cheio
     * @exception IndexOutOfBoundsException Caso índice seja menor do que zero
     */
    public void insertAt(int index, int value) {
        int arrayLength = data.length;
        if(index >= arrayLength) {
            throw new IndexOutOfBoundsException("Index fora do limite do array!");

        }

        if(index < 0) {
            throw new IndexOutOfBoundsException("Index não deve ser menor que 0!");
            
        }

        if(size >= arrayLength) {
            throw new IllegalStateException("Array cheio");

        }


        for(int i = size - 1; i >= index; i--) {
            data[i + 1] = data[i];

        }

        data[index] = value;
        size++;
        System.err.println(size);
    }

    /**
     * Método que faz deleção de um elemento em uma determinada posição do array,
     * Ao deletar o elemento será gerado um espaço vago no fim do array, sem criar gaps no meio de seu conteúdo
     * Método tem complexidade O(n) pois, em seu pior caso, toda extensão do array deve ser percorrida para executar a operação.
     * @param index Índice em que novo elemento será deletado
     * @exception IndexOutOfBoundsException Caso índice escolhido esteja fora dos limites do array
     * @exception IndexOutOfBoundsException Caso índice seja menor do que zero
     */
    public void deleteAt(int index) {
        if(index >= size) {
            throw new IndexOutOfBoundsException("Index fora do limite dos elementos válidos do array!");

        }

        if(index < 0) {
            throw new IndexOutOfBoundsException("Index não deve ser menor que 0!");

        }

        for(int i = index ; i < size - 1; i++) {
            data[i] = data[i + 1];

        }

        data[size - 1] = 0;
        size--;
    }

    /**
     * Método busca posição de um elemento no array
     * Método tem complexidade O(n) pois, em seu pior caso, toda extensao do array deve ser percorrida para executar a operação.
     * @param value Valor que está sendo buscado no array
     * @return Índice do primeiro valor correspondente encontrado ou -1 caso nada seja encontrado
     */
    public int find(int value) {
        for(int i = 0; i < size; i++) {
            if(data[i] == value) {
                return i;

            }

        }

        return -1;
    }

    /**
     * Método que faz o update de um elemento em uma determinada posição do array
     * Método tem complexidade O(1) pois independente do tamanho do array o novo valor é inserido com apenas uma operação
     * @param index Índice em que novo elemento será inserido
     * @param newValue Valor a ser inserido no array
     * @exception IndexOutOfBoundsException Caso índice escolhido esteja fora dos elementos válidos do array
     * @exception IndexOutOfBoundsException Caso índice seja menor do que zero
     */
    public void update(int index, int newValue) {
        if(index >= size) {
            throw new IndexOutOfBoundsException("Elemento inválido para update!");

        }

        if(index < 0) {
            throw new IndexOutOfBoundsException("Index não deve ser menor que 0!");
            
        }

        data[index] = newValue;
    }

    
}
