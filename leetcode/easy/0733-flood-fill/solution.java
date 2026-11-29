class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];

        // If the color is already the same, nothing needs to change.
        if (originalColor == color) {
            return image;
        }

        fill(image, sr, sc, originalColor, color);
        return image;
    }

    private void fill(int[][] image, int row, int col,
                      int originalColor, int newColor) {
        // Stop if outside the image or this pixel is a different color.
        if (row < 0 || row >= image.length ||
            col < 0 || col >= image[0].length ||
            image[row][col] != originalColor) {
            return;
        }

        image[row][col] = newColor;

        // Check the four pixels sharing a side.
        fill(image, row - 1, col, originalColor, newColor); // up
        fill(image, row + 1, col, originalColor, newColor); // down
        fill(image, row, col - 1, originalColor, newColor); // left
        fill(image, row, col + 1, originalColor, newColor); // right
    }
}