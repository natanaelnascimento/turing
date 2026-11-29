package extra;

import java.util.Calendar;

public abstract class Gerador {

	public static long codeGenerator() {
		Calendar instance = Calendar.getInstance();
		String parcial = "" + instance.get(Calendar.YEAR);
		String temp = "" + instance.get(Calendar.DAY_OF_YEAR);
		if(temp.length() < 2) {
			temp = "00" + temp;
		} else if(temp.length() < 3) {
			temp = "0" + temp;
		}
		parcial += temp;
		temp = "" + instance.get(Calendar.HOUR);
		if(temp.length() < 2) {
			temp = "0" + temp;
		}
		parcial += temp;
		temp = "" + instance.get(Calendar.MINUTE);
		if(temp.length() < 2) {
			temp = "0" + temp;
		}
		parcial += temp;
		temp = "" + instance.get(Calendar.SECOND);
		if(temp.length() < 2) {
			temp = "0" + temp;
		}
		parcial += temp;
		parcial += instance.get(Calendar.MILLISECOND);
		return Long.parseLong(parcial.substring(2));
	}

}
