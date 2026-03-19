package Model;

import java.util.ArrayList;

public interface DAO<T> {
	ArrayList<T> getAll();
	public boolean update(T t);
	public boolean insert(T t);
	public boolean delete(T t);


}
