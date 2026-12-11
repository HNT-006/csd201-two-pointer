# CSD201 - Two Pointers Practice

Tổng hợp 6 bài tập thực hành kỹ thuật **Two Pointers (Hai con trỏ)** được cài đặt bằng ngôn ngữ Java.

## Danh sách bài tập

| # | Bài | File | Kiểu | Ý chính | Time | Space |
| :-: | :--- | :--- | :---: | :--- | :---: | :---: |
| 1 | **Reverse Array** | [`ReverseArray.java`](./ReverseArray.java) | Ngược chiều | Dừng đúng chỗ với `left < right`, swap rồi dịch cả hai con trỏ | $O(n)$ | $O(1)$ |
| 2 | **Palindrome Array** | [`PalindromeArray.java`](./PalindromeArray.java) | Ngược chiều | Early return khi gặp cặp đầu tiên khác nhau | $O(n)$ | $O(1)$ |
| 3 | **Remove Element** | [`RemoveElement.java`](./RemoveElement.java) | Cùng chiều | `read` quét, `write` chỉ ghi khi `nums[read] != val`; `write` chính là `k` | $O(n)$ | $O(1)$ |
| 4 | **Two Sum II** | [`TwoSumII.java`](./TwoSumII.java) | Ngược chiều | Tổng lớn thì `right--`, tổng nhỏ thì `left++`; mảng sorted đảm bảo bỏ con trỏ không mất đáp án | $O(n)$ | $O(1)$ |
| 5 | **Container With Most Water** | [`ContainerWithMostWater.java`](./ContainerWithMostWater.java) | Ngược chiều | Luôn dịch cột thấp hơn vì cột đó đã hết giá trị; cập nhật `maxArea` trước khi dịch | $O(n)$ | $O(1)$ |
| 6 | **Remove Duplicates from Sorted Array** | [`RemoveDuplicates.java`](./RemoveDuplicates.java) | Cùng chiều | So `nums[read]` với phần tử vừa giữ gần nhất; mảng sorted nên các giá trị trùng nằm liền nhau | $O(n)$ | $O(1)$ |

## Cách biên dịch và chạy

```bash
javac TenFile.java
java TenFile