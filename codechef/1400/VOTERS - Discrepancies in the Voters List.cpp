import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scanner = new Scanner(System.in);
		int n1 = scanner.nextInt(), n2 = scanner.nextInt(), n3 = scanner.nextInt();
		
		Map<Integer, Integer> voters = new HashMap<>();
		for(int i = 1; i <= n1 + n2 + n3; i++) {
		    int id = scanner.nextInt();
		    voters.put(id, voters.getOrDefault(id, 0) + 1);
		}
		
		List<Integer> list = new ArrayList<>();
		
		for(int id : voters.keySet()) {
		    int vote = voters.get(id);
		    if(vote >= 2)
		        list.add(id);
		}
		
		Collections.sort(list);
		System.out.println(list.size());
		for(int num : list) 
		    System.out.println(num);

	}
}
