class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length()).append("#").append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        StringBuilder nums = new StringBuilder();
        int index = 0;
        int length = str.length();
        while (index < length) {
            char ch = str.charAt(index);
            if (Character.isDigit(ch)) {
                nums.append(ch);
                index++;
            } else if (ch == '#') {
                index++;
                int len = Integer.parseInt(nums.toString());
                String string = str.substring(index, index + len);
                result.add(string);
                index += len;
                nums.setLength(0);
            } else {
                index++;
            }
        }

        return result;
    }
}
