package java01.session4;

public class VolumeAndSurfaceArea {

	int width;
	int height;
	int length;

	public VolumeAndSurfaceArea(int[] size){
        width = size[0];
        length = size[1];
        height = size[2];
    }

	public int getWidth() {
		return width;
	}

	public int getLength() {
		return length;
	}

	public int getHeight() {
		return height;
	}

	public int getVolume() {
		return width * height * length;
	}

	public int getSurfaceArea() {
		return 2 * ((length * height) + (length * width) + (width * height));
	}

	public static void main(String args[]) {
		VolumeAndSurfaceArea block = new VolumeAndSurfaceArea(new int[] { 3, 4, 2 });
		assert block.getLength() == 4 : "Expect length = 4 for Solution([3, 4, 2])";
		assert block.getWidth() == 3 : "Expect width = 3 for Solution([3, 4, 2])";
		assert block.getHeight() == 2 : "Expect height = 2 for Solution([3, 4, 2])";
		assert block.getVolume() == 24 : "Expect volume = 24 for Solution([3, 4, 2])";
		assert block.getSurfaceArea() == 52 : "Expect surface area = 52 for Solution([3, 4, 2])";
		System.out.println("All test cases in main function passed");
	}
}

/*
 Problem Description
Complete the Solution class to represent a cube object.
Attribute requirements: The constructor should take an array as an argument. The array will contain 3 integers representing the width, length and height values of the cube. Initialize these attributes in the constructor.
Define these methods:

getWidth() should return the width of the cube

getLength() should return the length of the cube

getHeight() should return the height of the cube

getVolume() should return the volume of the cube

getSurfaceArea() should return the surface area of the cube


Example

Solution b = new Solution(new int[]{2,4,6}) -> creates a `Solution` object (which denotes a cube) with a width of `2`, length of `4` and height of `6`
b.getWidth() // -> 2
b.getLength() // -> 4
b.getHeight() // -> 6
b.getVolume() // -> 48
b.getSurfaceArea() // -> 88
(Credit: Codewars)


Hint: Write methods which return appropriate return values and make use of the appropriate attributes.

Hint: Volume is width x height x length and Surface area is 2 x ((length x height) + (length x width) + (width x height)).


Sample Input 1
Solution block = new Solution(new int[] { 3, 4, 2 });

block.getLength();

block.getWidth();

block.getHeight();

block.getVolume();

block.getSurfaceArea();

Sample Output 1
4

3

2

24

52

Explanation 1
length is 4, width is 3 and height is 2.

volume = 4 x 3 x 2 = 24

surface area = 2 x (4 x 2 + 4 x 3 + 3 x 2)
*/
