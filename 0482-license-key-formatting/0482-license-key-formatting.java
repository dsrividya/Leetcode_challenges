class Solution {
    public String licenseKeyFormatting(String s, int k) {

        s = s.replace("-", "").toUpperCase();

        StringBuilder result = new StringBuilder();

        int count = 0;

        for (int i = s.length() - 1; i >= 0; i--) {

            if (count == k) {
                result.append("-");
                count = 0;
            }

            result.append(s.charAt(i));
            count++;
        }

        return result.reverse().toString();
    }
}