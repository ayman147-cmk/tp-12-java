package test;

import java.io.Serializable;

public class Record implements Serializable {
	private static final long serialVersionUID = 1L;

	private String name;
	private int score;

	public Record(String name, int score) {
		this.name = name;
		this.score = score;
	}

	public String getName() {
		return name;
	}

	public int getScore() {
		return score;
	}

	@Override
	public String toString() {
		return "Record{name='" + name + "', score=" + score + "}";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Record))
			return false;
		Record r = (Record) obj;
		return score == r.score && name.equals(r.name);
	}

	@Override
	public int hashCode() {
		return name.hashCode() + score;
	}
}
