class Solution {
    // index = chữ số; index 0 và 1 không có chữ cái
    private static final String[] KEYPAD = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits.isEmpty()) return result;             // CHÌA KHÓA 1: tránh trả về [""]
        backtrack(digits, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String digits, int index,
                           StringBuilder sb, List<String> result) {
        if (index == digits.length()) {                  // đã chọn chữ cho mọi chữ số
            result.add(sb.toString());
            return;
        }
        String letters = KEYPAD[digits.charAt(index) - '0']; // CHÌA KHÓA 2: '4' - '0' = 4
        for (char c : letters.toCharArray()) {
            sb.append(c);                                // choose
            backtrack(digits, index + 1, sb, result);    // explore: sang chữ số tiếp theo
            sb.deleteCharAt(sb.length() - 1);            // un-choose
        }
    }
}