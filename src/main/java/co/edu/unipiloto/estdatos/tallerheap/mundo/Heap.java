/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unipiloto.estdatos.tallerheap.mundo;
import co.edu.unipiloto.estdatos.tallerheap.estructuras.IHeap;
import java.util.ArrayList;
/**
 *
 * @author USUARIO
 * @param <T>
 */
public class Heap<T extends Comparable<T>> implements IHeap<T>
{
    private ArrayList<T> data;
    private boolean isMaxHeap;

    public Heap(boolean isMaxHeap)
    {
        this.data = new ArrayList<>();
        this.isMaxHeap = isMaxHeap;
    }

    @Override
    public void add(T elemento)
    {
        data.add(elemento);
        siftUp();
    }

    @Override
    public T peek()
    {
        if(data.isEmpty()) return null;
        return data.get(0);
    }

    @Override
    public T poll()
    {
        if(data.isEmpty()) return null;

        T root = data.get(0);
        T last = data.remove(data.size() - 1);

        if(!data.isEmpty())
        {
            data.set(0, last);
            siftDown();
        }

        return root;
    }

    @Override
    public int size()
    {
        return data.size();
    }

    @Override
    public boolean isEmpty()
    {
        return data.isEmpty();
    }

    private boolean compare(T a, T b)
    {
        if(isMaxHeap)
            return a.compareTo(b) > 0;
        else
            return a.compareTo(b) < 0;
    }

    @Override
    public void siftUp()
    {
        int i = data.size() - 1;

        while(i > 0)
        {
            int parent = (i - 1) / 2;

            if(compare(data.get(i), data.get(parent)))
            {
                swap(i, parent);
                i = parent;
            }
            else break;
        }
    }

    @Override
    public void siftDown()
    {
        int i = 0;
        int size = data.size();

        while(true)
        {
            int left = 2*i + 1;
            int right = 2*i + 2;
            int best = i;

            if(left < size && compare(data.get(left), data.get(best)))
                best = left;

            if(right < size && compare(data.get(right), data.get(best)))
                best = right;

            if(best != i)
            {
                swap(i, best);
                i = best;
            }
            else break;
        }
    }

    private void swap(int i, int j)
    {
        T temp = data.get(i);
        data.set(i, data.get(j));
        data.set(j, temp);
    }

    public ArrayList<T> toList()
    {
        return new ArrayList<>(data);
    }
}
