class Solution {
    public int compareVersion(String version1, String version2) {
        int i = 0;
        int j = 0;

        while (i < version1.length() || j < version2.length()) {
            int Version1 = 0;
            int Version2 = 0;

            while (i < version1.length() && version1.charAt(i) != '.') {
                Version1 = Version1 * 10 + (version1.charAt(i) - '0');
                i++;
            }
            while (j < version2.length() && version2.charAt(j) != '.') {
                Version2 = Version2 * 10 + (version2.charAt(j) - '0');
                j++;
            }

            if (Version1 < Version2) {
                return -1;
            }
            if (Version1 > Version2) {
                return 1;
            }
            i++;
            j++;
        }
        return 0;
    }
}