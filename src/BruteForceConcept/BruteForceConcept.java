package BruteForceConcept;

public class BruteForceConcept {
	/// ================================
	/// BruteForce - 완전탐색 ( 재귀 / DFS / 순열 / 조합 / Set(백트래킹) )
	//  - "가능한 모든 경우"를 직접 만들어서 조건을 검사하는 방식
	//  - 경우의 수가 방대할 경우 시간초과가 발생
	//      -> "DFS + 백트래킹"으로 가지치기가 핵심!
	//  - DFS는 재귀 or Stack 구조로 동작
	//		-> "선택 > 재귀 > 원복" 패턴이 기본 뼈대 (재귀구조를 권장)
	/// ================================
	//  - 완전탐색 문법패턴
	//		1) 재귀함수 기초 : 종료조건 & 호출조건 설계
	//		2) 순열(Permutation) : 순서가 중요한 경우들, visited[]로 중복사용방지 + 백트래킹
	//		3) 조합(Combination) : 순서없는 집합 경우들, start 인덱스로 중복제거
	//			ex) 3개중 길이 2를 순열or조합으로 뽑는다고 하면?
	//				3P2 = 3 * 2 = 6 : AB, AC, BA, BC, CA, CB
	//				3C2 = 3 * 2 % 2 = 3 : AB, AC, BC
	//		4) Set 기반 백트래킹 : 방문/선택을 Set으로 관리 -> "add > dfs > remove원복"
	//		5) 소수찾기(isPrime) : 소수 판별 알고리즘
	/// ================================

	public static void BruteForcePractice() {
		System.out.println("================ BruteForcePractice ================");
		RecursionSumBasic();
		PermutationDfsBasic();
		CombinationDfsBasic();

		IsPrimeBasic();
		System.out.println("\n\n");
	}

	// 1. 재귀함수 기초
	private static void RecursionSumBasic() {
		int result = sum(10);
		System.out.println("1부터 10까지의 합 : " + result);
	}
	static int sum(int n) {
		if (n == 1) {				// 종료조건부 설계
			return 1;
		}
		return n + sum(n - 1);	// 재귀호출부 설계
	}

	// 2. 순열 - DFS
	private static void PermutationDfsBasic() {
		String input = "ABCDE";
		// 방문체크 배열
		boolean[] visited = new boolean[input.length()];
		// 탐색결과 배열
		char[] arr = new char[input.length()];
		permutationDfs(0, input, visited, arr);
	}
	static void permutationDfs(int level, String input, boolean[] visited, char[] arr) {
		// 탐색과정부 설계 : 부분결과에 대해 체크 or 검사 등 도출값 수행
		if (level != 0) {
			System.out.println("[perm] " + new String(arr, 0, level));
		}
		// 종료조건부 설계 : 문자열 길이만큼 채웠으므로
		if (level == input.length()) {
			return;
		}
		// 재귀호출부 설계 : 방문+체크 & 다음깊이호출
		for (int i = 0; i < input.length(); i++) {		// 모든 시작후보를 돌면서 미선택 문자를
			if (!visited[i]) {
				visited[i] = true;						// 방문처리
				arr[level] = input.charAt(i);			// 순열누적(option)
				permutationDfs(level + 1, input, visited, arr);
				visited[i] = false;						// 백트래킹 - 원상복구하여 다음순서조합을 시도
			}
		}
	}

	// 3. 조합 - DFS
	private static void CombinationDfsBasic() {
		String input = "ABCDE";
		// 방문체크 & 탐색결과 배열
		char[] picked = new char[input.length()];
		combinationDfs(0, 0, input, picked);
	}
	static void combinationDfs(int level, int start, String input, char[] picked) {
		// 탐색과정부 설계 : 부분결과에 대해 체크 or 검사 등 도출값 수행
		if (level != 0) {
			System.out.println("[comb] " + new String(picked, 0, level));
		}
		// start 부터 순회
		// -> 순열과 달리 "고정된 원소순서에 따라 탐색"하므로 순서에 따른 중복조합이 발생하지 않음!!
		for (int i = start; i < input.length(); i++) {
			picked[level] = input.charAt(i);
			combinationDfs(level+1, i+1, input, picked);
		}
	}

	// 4. SET 기반 백트래킹
	private static void SetBasedBacktrackingBasic() {

	}

	// 5. 소수찾기
	private static void IsPrimeBasic() {
		int input = 10;
		boolean result = isPrime(input);
	}
	static boolean isPrime(int n) {
		// 0과 1 필터링
		if (n < 2) {
			return false;
		}
		// 2 to n/2 까지 하나씩 나눠보기 -> 나누어 떨어지면(==나머지가 0이면) 소수!
		for (int i = 2; i <= n/2; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}
}
