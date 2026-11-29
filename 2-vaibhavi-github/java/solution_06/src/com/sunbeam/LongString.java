package com.sunbeam;

public class LongString {

	private String ch;

	public LongString() {

	}

	public LongString(String ch) {
		this.ch = ch;
	}

	public void setCh(String ch) throws ExceptionLineTooLong {
		if (ch.length() > 80)
			throw new ExceptionLineTooLong(ch, ch.length());
		this.ch = ch;

	}

	public String getCh() {
		return ch;
	}

	@Override
	public String toString() {
		return "Longstring [ch=" + ch + "]";
	}

}
