import java.util.ArrayList;
import java.util.Iterator;

public class Exp69_1 {
	public static void main(String[] args) {
		ArrayList<String> listName = new ArrayList<>();
		listName.add("佐藤");
		listName.add("鈴木");
		listName.add("高橋");
		listName.add("田中");
		listName.add("伊藤");
		listName.add("渡辺");
		listName.add("山本");
		listName.add("佐藤");
		listName.add("小林");
		listName.add("加藤");
		
		String name = "小林";
		
		boolean flag = false;
		
		for(int i = 0; i < listName.size(); i++) {
			if(listName.get(i).equals(name)) {
				flag = true;
			}
		}
		
		if(flag == true) {
			System.out.println("見つかりました");
		}else {
			System.out.println("見つかりませんでした");
		}

		if(listName.contains(name)) {
			System.out.println("見つかりました");
		}else {
			System.out.println("見つかりませんでした ");
		}
		
		int index = listName.indexOf(name);
		if(index >= 0) {
			System.out.println(name + "は" + index + "番目に保存されています");
		}else {
			System.out.println("リストには含まれていませんでした。");
		}
		
		String nameTwice = "佐藤";
		int indexTwice = listName.lastIndexOf(nameTwice);
		
		if(indexTwice >= 0) {
			System.out.println(indexTwice + "番目に保存されています");
		}else {
			System.out.println("リストには含まれていませんでした");
		}
		
		ArrayList<Integer> listNum = new ArrayList<>();
		
		for(int i = 1; i <= 15; i++) {
			listNum.add(i);
		}
		
//		listNum.add(30,30);
		
//		for(int i : listNum) {
//			if(i % 3 == 0) {
//				listNum.remove(listNum.indexOf(i));
//			}
//		}
	
		Iterator<Integer> it = listNum.iterator();
		
		while(it.hasNext()) {
			Integer value = it.next();
			if(value % 3 == 0) {
				it.remove();
			}
		}
	}
	
}